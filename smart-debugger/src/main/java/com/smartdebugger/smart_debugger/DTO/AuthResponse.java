package com.smartdebugger.smart_debugger.DTO;

public class AuthResponse {

    private boolean success;
    private String message;

    // Default constructor
    public AuthResponse() {}

    // Parameterized constructor
    public AuthResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}