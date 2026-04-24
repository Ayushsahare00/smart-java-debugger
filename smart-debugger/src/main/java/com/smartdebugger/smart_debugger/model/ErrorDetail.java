package com.smartdebugger.smart_debugger.model;


public class ErrorDetail {

    private int line;
    private String message;
    private String explanation;
    private String suggestedFix;

    public ErrorDetail() {
    }

    public ErrorDetail(int line, String message, String explanation, String suggestedFix) {
        this.line = line;
        this.message = message;
        this.explanation = explanation;
        this.suggestedFix = suggestedFix;
    }

    public int getLine() {
        return line;
    }

    public void setLine(int line) {
        this.line = line;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public String getSuggestedFix() {
        return suggestedFix;
    }

    public void setSuggestedFix(String suggestedFix) {
        this.suggestedFix = suggestedFix;
    }
}