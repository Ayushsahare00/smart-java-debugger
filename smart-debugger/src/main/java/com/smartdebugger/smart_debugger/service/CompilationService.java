package com.smartdebugger.smart_debugger.service;

import com.smartdebugger.smart_debugger.DTO.CompileResponse;
import com.smartdebugger.smart_debugger.analysis.ASTAnalyzer;
import com.smartdebugger.smart_debugger.analysis.RuleEngine;
import com.smartdebugger.smart_debugger.model.ErrorDetail;
import com.smartdebugger.smart_debugger.model.ExecutionHistory;
import com.smartdebugger.smart_debugger.model.User;
import com.smartdebugger.smart_debugger.repository.ExecutionHistoryRepository;
import com.smartdebugger.smart_debugger.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.file.*;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class CompilationService {

    @Autowired
    private ErrorAnalyzerService errorAnalyzerService;

    @Autowired
    private ASTAnalyzer astAnalyzer;

    @Autowired
    private RuleEngine ruleEngine;

    @Autowired
    private ExecutionHistoryRepository historyRepository;

    @Autowired
    private UserRepository userRepository;

    public CompileResponse compileAndRun(String username, String code) {

        System.out.println("🔥 API HIT: " + username); // DEBUG

        CompileResponse response = new CompileResponse();
        Path tempDir = null;

        try {

            tempDir = Files.createTempDirectory("smart-debugger-");

            String className = extractClassName(code);
            Path javaFile = tempDir.resolve(className + ".java");

            Files.write(javaFile, code.getBytes());

            //  Logical Analysis
            List<ErrorDetail> astIssues = astAnalyzer.analyze(code);
            List<ErrorDetail> ruleIssues = ruleEngine.applyRules(code);
            astIssues.addAll(ruleIssues);
            response.setLogicalIssues(astIssues);

            //  COMPILE
            ProcessBuilder compileBuilder = new ProcessBuilder("javac", javaFile.toString());
            compileBuilder.directory(tempDir.toFile());
            Process compileProcess = compileBuilder.start();

            BufferedReader compileErrorReader =
                    new BufferedReader(new InputStreamReader(compileProcess.getErrorStream()));

            StringBuilder compileErrors = new StringBuilder();
            String line;

            while ((line = compileErrorReader.readLine()) != null) {
                compileErrors.append(line).append("\n");
            }

            int compileExitCode = compileProcess.waitFor();

            if (compileExitCode != 0) {

                String compileError = compileErrors.toString();

                response.setCompilationSuccess(false);
                response.setCompilationError(compileError);
                response.setErrorLine(extractLineNumber(compileError));

                response.setErrorType(errorAnalyzerService.getErrorType(compileError));
                response.setExplanation(errorAnalyzerService.getExplanation(compileError));
                response.setSuggestion(errorAnalyzerService.getSuggestion(compileError));
                response.setExample(errorAnalyzerService.getExample(compileError));

                saveHistory(username, code, response);
                return response;
            }

            //  RUN
            ProcessBuilder runBuilder = new ProcessBuilder("java", className);
            runBuilder.directory(tempDir.toFile());
            Process runProcess = runBuilder.start();

            boolean finished = runProcess.waitFor(5, TimeUnit.SECONDS);

            if (!finished) {
                runProcess.destroyForcibly();

                String error = "Execution timed out";

                response.setCompilationSuccess(true);
                response.setRuntimeError(error);

                response.setErrorType(errorAnalyzerService.getErrorType(error));
                response.setExplanation(errorAnalyzerService.getExplanation(error));
                response.setSuggestion(errorAnalyzerService.getSuggestion(error));
                response.setExample(errorAnalyzerService.getExample(error));

                saveHistory(username, code, response);
                return response;
            }

            //  Runtime Error
            BufferedReader runtimeErrorReader =
                    new BufferedReader(new InputStreamReader(runProcess.getErrorStream()));

            StringBuilder runtimeErrors = new StringBuilder();

            while ((line = runtimeErrorReader.readLine()) != null) {
                runtimeErrors.append(line).append("\n");
            }

            if (runtimeErrors.length() > 0) {

                String runtimeError = runtimeErrors.toString();

                response.setCompilationSuccess(true);
                response.setRuntimeError(runtimeError);
                response.setErrorLine(extractLineNumber(runtimeError));

                response.setErrorType(errorAnalyzerService.getErrorType(runtimeError));
                response.setExplanation(errorAnalyzerService.getExplanation(runtimeError));
                response.setSuggestion(errorAnalyzerService.getSuggestion(runtimeError));
                response.setExample(errorAnalyzerService.getExample(runtimeError));

                saveHistory(username, code, response);
                return response;
            }

            //  OUTPUT
            BufferedReader outputReader =
                    new BufferedReader(new InputStreamReader(runProcess.getInputStream()));

            StringBuilder output = new StringBuilder();

            while ((line = outputReader.readLine()) != null) {
                output.append(line).append("\n");
            }

            response.setCompilationSuccess(true);
            response.setOutput(output.toString().trim());
            response.setErrorType("NONE");

            saveHistory(username, code, response);
            return response;

        } catch (Exception e) {

            e.printStackTrace(); // DEBUG

            response.setCompilationSuccess(false);
            response.setCompilationError(e.getMessage());

            response.setErrorType("Internal Error");
            response.setExplanation("Something went wrong in the backend.");
            response.setSuggestion("Check server logs.");
            response.setExample("");

            saveHistory(username, code, response);
            return response;

        } finally {
            if (tempDir != null) {
                try {
                    Files.walk(tempDir)
                            .sorted((a, b) -> b.compareTo(a))
                            .forEach(path -> {
                                try {
                                    Files.delete(path);
                                } catch (IOException ignored) {}
                            });
                } catch (IOException ignored) {}
            }
        }
    }

    // FIXED METHOD
    private void saveHistory(String username, String code, CompileResponse response) {

        try {
            User user = userRepository.findByUsername(username).orElse(null);

            //  AUTO CREATE USER (MAIN FIX)
            if (user == null) {
                user = new User();
                user.setUsername(username);
                userRepository.save(user);

                System.out.println(" New user created: " + username);
            }

            ExecutionHistory history = new ExecutionHistory();
            history.setUser(user);
            history.setCode(code);
            history.setOutput(response.getOutput());
            history.setRuntimeError(response.getRuntimeError());
            history.setExplanation(response.getExplanation());
            history.setSuggestion(response.getSuggestion());
            history.setCompilationSuccess(response.isCompilationSuccess());
            history.setErrorType(response.getErrorType());

            historyRepository.save(history);

            System.out.println(" History saved for: " + username);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String extractClassName(String code) {
        Pattern pattern = Pattern.compile("public\\s+class\\s+(\\w+)");
        Matcher matcher = pattern.matcher(code);

        if (matcher.find()) {
            return matcher.group(1);
        }

        return "Demo";
    }

    private Integer extractLineNumber(String message) {

        if (message == null) return null;

        Pattern compilePattern = Pattern.compile("\\.java:(\\d+):");
        Matcher compileMatcher = compilePattern.matcher(message);

        if (compileMatcher.find()) {
            return Integer.parseInt(compileMatcher.group(1));
        }

        Pattern runtimePattern = Pattern.compile("\\.java:(\\d+)\\)");
        Matcher runtimeMatcher = runtimePattern.matcher(message);

        if (runtimeMatcher.find()) {
            return Integer.parseInt(runtimeMatcher.group(1));
        }

        return null;
    }
}