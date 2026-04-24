package com.smartdebugger.smart_debugger.dto;

public class ExecutionResponse {

    private String output;
    private String compilationError;
    private String runtimeError;
    private String explanation;
    private String suggestion;

    public ExecutionResponse() {}

    public ExecutionResponse(String output, String compilationError,
                             String runtimeError, String explanation,
                             String suggestion) {
        this.output = output;
        this.compilationError = compilationError;
        this.runtimeError = runtimeError;
        this.explanation = explanation;
        this.suggestion = suggestion;
    }

    public String getOutput() { return output; }
    public String getCompilationError() { return compilationError; }
    public String getRuntimeError() { return runtimeError; }
    public String getExplanation() { return explanation; }
    public String getSuggestion() { return suggestion; }
}