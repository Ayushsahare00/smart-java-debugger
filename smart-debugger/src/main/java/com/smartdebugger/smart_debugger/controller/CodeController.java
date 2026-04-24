package com.smartdebugger.smart_debugger.controller;

import com.smartdebugger.smart_debugger.DTO.CompileResponse;
import com.smartdebugger.smart_debugger.DTO.CodeRequest;
import com.smartdebugger.smart_debugger.service.CompilationService;

import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/api/code")
public class CodeController {

    private final CompilationService compilationService;

    public CodeController(CompilationService compilationService) {
        this.compilationService = compilationService;
    }

    @PostMapping("/compile-only")
    public CompileResponse compile(@RequestBody CodeRequest request) {

        return compilationService.compileAndRun(
                request.getUsername(),
                request.getCode()
        );
    }
}