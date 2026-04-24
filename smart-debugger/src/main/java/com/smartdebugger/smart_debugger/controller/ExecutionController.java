package com.smartdebugger.smart_debugger.controller;

import com.smartdebugger.smart_debugger.service.CodeExecutionService;
import com.smartdebugger.smart_debugger.model.ExecutionHistory;
import com.smartdebugger.smart_debugger.repository.ExecutionHistoryRepository;
import com.smartdebugger.smart_debugger.repository.UserRepository;
import com.smartdebugger.smart_debugger.model.User;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/code")
@CrossOrigin(origins = "*")
public class ExecutionController {

    private final CodeExecutionService codeExecutionService;
    private final ExecutionHistoryRepository historyRepository;
    private final UserRepository userRepository;

    public ExecutionController(CodeExecutionService codeExecutionService,
                               ExecutionHistoryRepository historyRepository,
                               UserRepository userRepository) {
        this.codeExecutionService = codeExecutionService;
        this.historyRepository = historyRepository;
        this.userRepository = userRepository;
    }

    @PostMapping("/compile")
    public Map<String, Object> execute(@RequestBody Map<String, String> request) {

        String code = request.get("code");
        String username = request.get("username");

        // Correct method call
        Map<String, Object> result = codeExecutionService.compileAndRun(code);

        // SAVE HISTORY
        User user = userRepository.findByUsername(username).orElse(null);

        if (user != null) {
            ExecutionHistory history = new ExecutionHistory();
            history.setCode(code);
            history.setOutput((String) result.get("output"));
            history.setCompilationError((String) result.get("compilationError"));
            history.setRuntimeError((String) result.get("runtimeError"));
            history.setExplanation((String) result.get("explanation"));
            history.setSuggestion((String) result.get("suggestion"));
            history.setErrorType((String) result.get("errorType"));
            history.setCompilationSuccess(
                    ((String) result.get("compilationError")).isEmpty()
            );
            history.setUser(user);

            historyRepository.save(history);
        }

        return result;
    }
}