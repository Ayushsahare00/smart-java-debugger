package com.smartdebugger.smart_debugger.service;

import com.smartdebugger.smart_debugger.model.ExecutionHistory;
import com.smartdebugger.smart_debugger.model.User;
import com.smartdebugger.smart_debugger.repository.ExecutionHistoryRepository;
import com.smartdebugger.smart_debugger.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ExecutionService {

    private final ExecutionHistoryRepository historyRepository;
    private final UserRepository userRepository;

    public ExecutionService(ExecutionHistoryRepository historyRepository,
                            UserRepository userRepository) {
        this.historyRepository = historyRepository;
        this.userRepository = userRepository;
    }

    public ExecutionHistory executeAndSave(String code, Long userId,
                                           String output,
                                           String compilationError,
                                           String runtimeError,
                                           String explanation,
                                           String suggestion) {

        Optional<User> userOpt = userRepository.findById(userId);

        User user = userOpt.orElse(null);

        //  Detect error type
        String errorType = "NONE";
        boolean compilationSuccess = true;

        if (compilationError != null && !compilationError.isEmpty()) {
            errorType = "COMPILE";
            compilationSuccess = false;
        } else if (runtimeError != null && !runtimeError.isEmpty()) {
            errorType = "RUNTIME";
        }

        ExecutionHistory history = new ExecutionHistory();
        history.setCode(code);
        history.setOutput(output);
        history.setCompilationError(compilationError);
        history.setRuntimeError(runtimeError);
        history.setExplanation(explanation);
        history.setSuggestion(suggestion);
        history.setCompilationSuccess(compilationSuccess);
        history.setErrorType(errorType);
        history.setUser(user);

        return historyRepository.save(history);
    }
}