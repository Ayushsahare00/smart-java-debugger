package com.smartdebugger.smart_debugger.DTO;

public class RegisterRequest {

    private String username;
    private String password;
    private String email;

    // Default constructor (important)
    public RegisterRequest() {}

    // Parameterized constructor (optional)
    public RegisterRequest(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getEmail() { return email; }

    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setEmail(String email) { this.email = email; }
}