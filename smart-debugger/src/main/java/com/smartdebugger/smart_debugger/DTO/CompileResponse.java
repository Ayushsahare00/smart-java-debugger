package com.smartdebugger.smart_debugger.DTO;

import com.smartdebugger.smart_debugger.model.ErrorDetail;
import java.util.List;

public class CompileResponse {

    private boolean compilationSuccess;

    private String compilationError;
    private String runtimeError;
    private String output;

    private String errorType;
    private String explanation;
    private String suggestion;
    private String example;

    private Integer errorLine;


    private List<ErrorDetail> logicalIssues;

    // ===== Constructors (recommended) =====
    public CompileResponse() {}

    public boolean isCompilationSuccess() {
        return compilationSuccess;
    }
    public void setCompilationSuccess(boolean compilationSuccess) {
        this.compilationSuccess = compilationSuccess;
    }

    public String getCompilationError() {
        return compilationError;
    }
    public void setCompilationError(String compilationError) {
        this.compilationError = compilationError;
    }

    public String getRuntimeError() {
        return runtimeError;
    }
    public void setRuntimeError(String runtimeError) {
        this.runtimeError = runtimeError;
    }

    public String getOutput() {
        return output;
    }
    public void setOutput(String output) {
        this.output = output;
    }

    public String getExplanation() {
        return explanation;
    }
    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public String getSuggestion() {
        return suggestion;
    }
    public void setSuggestion(String suggestion) {
        this.suggestion = suggestion;
    }

    public Integer getErrorLine() {
        return errorLine;
    }
    public void setErrorLine(Integer errorLine) {
        this.errorLine = errorLine;
    }

    public String getErrorType() {
        return errorType;
    }
    public void setErrorType(String errorType) {
        this.errorType = errorType;
    }

    public String getExample() {
        return example;
    }
    public void setExample(String example) {
        this.example = example;
    }

    public List<ErrorDetail> getLogicalIssues() {
        return logicalIssues;
    }
    public void setLogicalIssues(List<ErrorDetail> logicalIssues) {
        this.logicalIssues = logicalIssues;
    }
}