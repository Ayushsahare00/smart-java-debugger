package com.smartdebugger.smart_debugger.model;

import jakarta.persistence.*;

@Entity
@Table(name = "errors")
public class Error {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String message;

    private String type; // compile / runtime

    private Long userId;

    // Constructors
    public Error() {}

    public Error(String message, String type, Long userId) {
        this.message = message;
        this.type = type;
        this.userId = userId;
    }


    public Long getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}