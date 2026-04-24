package com.smartdebugger.smart_debugger.service;

import com.smartdebugger.smart_debugger.repository.ExecutionHistoryRepository;
import com.smartdebugger.smart_debugger.model.User;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ErrorAnalyticsService {

    private final ExecutionHistoryRepository historyRepository;

    public ErrorAnalyticsService(ExecutionHistoryRepository historyRepository) {
        this.historyRepository = historyRepository;
    }

    public Map<String, Object> getUserErrorSummary(User user) {

        List<Object[]> results = historyRepository.countErrorsByUser(user.getId());

        Map<String, Integer> errorCount = new HashMap<>();

        int totalErrors = 0;

        for (Object[] row : results) {
            String errorType = (String) row[0];
            Long count = (Long) row[1];

            int value = count.intValue();
            errorCount.put(errorType, value);
            totalErrors += value;
        }

        //  MOST FREQUENT ERROR
        String mostFrequentError = null;
        int max = 0;

        for (Map.Entry<String, Integer> entry : errorCount.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                mostFrequentError = entry.getKey();
            }
        }


        String finalSuggestion = generateAdvancedSuggestion(mostFrequentError, totalErrors);

        Map<String, Object> response = new HashMap<>();
        response.put("errorStats", errorCount);
        response.put("mostFrequentError", mostFrequentError);
        response.put("finalSuggestion", finalSuggestion);

        return response;
    }


    private String generateAdvancedSuggestion(String errorType, int totalErrors) {

        if (errorType == null) {
            return "Excellent work! You are writing clean code with no major errors. Keep it up 🚀";
        }

        String base;

        switch (errorType) {

            case "NullPointerException":
                base = "You frequently face NullPointerException. Focus on proper object initialization and null checks.";
                break;

            case "ArrayIndexOutOfBoundsException":
                base = "You often access invalid array indexes. Always validate array length before accessing elements.";
                break;

            case "ArithmeticException":
                base = "You are encountering division by zero errors. Add validation checks before performing arithmetic operations.";
                break;

            case "Compilation Error":
                base = "You are making syntax mistakes. Practice Java syntax, semicolons, and correct variable declarations.";
                break;

            case "Syntax Error":
                base = "Focus on improving your coding structure and syntax correctness.";
                break;

            default:
                base = "You are facing multiple types of errors. Carefully read error messages and practice debugging.";
        }

        // 🔥 ADD LEVEL BASED IMPROVEMENT MESSAGE
        if (totalErrors > 20) {
            return base + "  High error rate detected. Practice basic concepts and write small programs daily.";
        } else if (totalErrors > 10) {
            return base + " ️ Moderate error rate. You are improving, but need more practice.";
        } else {
            return base + " 👍 Good progress. Keep practicing to become more consistent.";
        }
    }
}