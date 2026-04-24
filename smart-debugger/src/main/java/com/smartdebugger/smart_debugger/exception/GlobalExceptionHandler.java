package com.smartdebugger.smart_debugger.exception;

import org.springframework.web.bind.annotation.*;
import com.smartdebugger.smart_debugger.DTO.AuthResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public AuthResponse handleException(Exception ex) {

        return new AuthResponse(
                false,
                ex.getMessage() != null ? ex.getMessage() : "Something went wrong"
        );
    }
}