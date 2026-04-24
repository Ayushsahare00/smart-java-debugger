package com.smartdebugger.smart_debugger.DTO;

public class CodeRequest {

    private String username;
    private String code;

    // Default constructor
    public CodeRequest() {}

    // Parameterized constructor (optional)
    public CodeRequest(String username, String code) {
        this.username = username;
        this.code = code;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
}