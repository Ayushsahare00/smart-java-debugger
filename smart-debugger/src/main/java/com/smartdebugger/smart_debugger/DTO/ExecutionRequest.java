package com.smartdebugger.smart_debugger.dto;

public class ExecutionRequest {

    private String code;
    private Long userId;

    public ExecutionRequest() {}

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}