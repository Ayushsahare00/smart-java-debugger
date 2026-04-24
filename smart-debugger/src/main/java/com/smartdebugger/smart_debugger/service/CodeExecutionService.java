package com.smartdebugger.smart_debugger.service;

import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.TimeUnit;

@Service
public class CodeExecutionService {

    public Map<String, Object> compileAndRun(String code) {

        Map<String, Object> result = new HashMap<>();

        String compilationError = "";
        String runtimeError = "";
        String output = "";

        try {


            code = preprocessCode(code);


            Path tempDir = Files.createTempDirectory("smart-debugger");
            File javaFile = new File(tempDir.toFile(), "Demo.java");


            Files.write(javaFile.toPath(), code.getBytes());


            Process compileProcess = new ProcessBuilder("javac", javaFile.getAbsolutePath())
                    .redirectErrorStream(true)
                    .start();

            String compileOutput = readStream(compileProcess.getInputStream());
            compileProcess.waitFor();

            if (!compileOutput.isEmpty()) {
                compilationError = compileOutput;
            }


            if (compilationError.isEmpty()) {

                Process runProcess = new ProcessBuilder("java", "-cp", tempDir.toString(), "Demo")
                        .redirectErrorStream(true)
                        .start();

                boolean finished = runProcess.waitFor(3, TimeUnit.SECONDS);

                if (!finished) {
                    runProcess.destroyForcibly();
                    runtimeError = "TIMEOUT";
                } else {
                    String runOutput = readStream(runProcess.getInputStream());
                    output = runOutput;

                    if (runOutput.contains("Exception") || runOutput.contains("Error")) {
                        runtimeError = runOutput;
                    }
                }
            }

        } catch (Exception e) {
            runtimeError = e.getMessage();
        }

        //  No output case
        if (output.trim().isEmpty() && compilationError.isEmpty() && runtimeError.isEmpty()) {
            output = "Program executed successfully (no output)";
        }


        String errorType = "NONE";
        String explanation = "";
        String suggestion = "";
        String lineNumber = "";

        String fullError = !compilationError.isEmpty() ? compilationError : runtimeError;

        //  Extract line number
        try {
            if (fullError.contains(".java:")) {
                String[] parts = fullError.split(".java:");
                if (parts.length > 1) {
                    lineNumber = parts[1].split(":")[0];
                }
            }
        } catch (Exception ignored) {}

        if (!compilationError.isEmpty()) {

            if (fullError.contains("';' expected")) {
                errorType = "Syntax Error";
                explanation = "Missing semicolon.";
                suggestion = "Add ';' at end of statement.";
            }

            else if (fullError.contains("cannot find symbol")) {
                errorType = "Compilation Error";
                explanation = "Undefined variable or method.";
                suggestion = "Check declaration and spelling.";
            }

            else if (fullError.contains("should be declared in a file named")) {
                errorType = "Class Name Mismatch";
                explanation = "Class name must match file name.";
                suggestion = "Remove 'public' or rename class.";
            }

            else {
                errorType = "Compilation Error";
                explanation = "Syntax issue in code.";
                suggestion = "Check error line carefully.";
            }
        }

        else if (!runtimeError.isEmpty()) {

            if (runtimeError.equals("TIMEOUT")) {
                errorType = "Infinite Loop / Timeout";
                explanation = "Your program is running too long and not stopping.";
                suggestion = "Check for infinite loops like while(true).";
            }

            else if (fullError.contains("NullPointerException")) {
                errorType = "NullPointerException";
                explanation = "Using null object.";
                suggestion = "Initialize object before use.";
            }

            else if (fullError.contains("ArrayIndexOutOfBoundsException")) {
                errorType = "Array Index Error";
                explanation = "Invalid array index.";
                suggestion = "Check array bounds.";
            }

            else if (fullError.contains("ArithmeticException")) {
                errorType = "ArithmeticException";
                explanation = "Division by zero.";
                suggestion = "Check divisor before division.";
            }

            else if (fullError.contains("StringIndexOutOfBoundsException")) {
                errorType = "String Index Error";
                explanation = "Invalid string index.";
                suggestion = "Check string length.";
            }

            else if (fullError.contains("NumberFormatException")) {
                errorType = "Number Format Error";
                explanation = "Invalid number input.";
                suggestion = "Enter valid number.";
            }

            else {
                errorType = "Runtime Error";
                explanation = "Unexpected runtime issue.";
                suggestion = "Check logic and inputs.";
            }
        }

        if (!lineNumber.isEmpty()) {
            explanation += " (Line: " + lineNumber + ")";
        }

        // =============================
        // 🔥 FINAL RESPONSE
        // =============================
        result.put("output", output);
        result.put("compilationError", compilationError);
        result.put("runtimeError", runtimeError);
        result.put("errorType", errorType);
        result.put("explanation", explanation);
        result.put("suggestion", suggestion);
        result.put("lineNumber", lineNumber);
        result.put("note", "Note: 'public' removed for flexible execution");

        return result;
    }

    //  Remove 'public'
    private String preprocessCode(String code) {
        if (code.contains("public class")) {
            code = code.replaceFirst("public class", "class");
        }
        return code;
    }


    private String readStream(InputStream inputStream) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder output = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            output.append(line).append("\n");
        }

        return output.toString();
    }
}