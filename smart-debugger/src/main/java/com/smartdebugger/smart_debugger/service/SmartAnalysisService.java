package com.smartdebugger.smart_debugger.service;

import org.springframework.stereotype.Service;

@Service
public class SmartAnalysisService {

    public String getExplanation(String compileError, String runtimeError) {

        if (compileError != null && compileError.contains("cannot find symbol")) {
            return "You are using a variable or method that is not declared.";
        }

        if (runtimeError != null && runtimeError.contains("NullPointerException")) {
            return "You are trying to use a null object.";
        }

        if (runtimeError != null && runtimeError.contains("ArithmeticException")) {
            return "You are dividing by zero.";
        }

        return "No major issues detected.";
    }

    public String getSuggestion(String compileError, String runtimeError) {

        if (compileError != null && compileError.contains("cannot find symbol")) {
            return "Check variable names and declarations.";
        }

        if (runtimeError != null && runtimeError.contains("NullPointerException")) {
            return "Initialize object before using it.";
        }

        if (runtimeError != null && runtimeError.contains("ArithmeticException")) {
            return "Add check before division.";
        }

        return "Code looks good.";
    }
}