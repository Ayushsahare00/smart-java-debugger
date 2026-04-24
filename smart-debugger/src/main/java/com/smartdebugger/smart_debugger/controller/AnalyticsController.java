package com.smartdebugger.smart_debugger.controller;

import com.smartdebugger.smart_debugger.model.User;
import com.smartdebugger.smart_debugger.repository.UserRepository;
import com.smartdebugger.smart_debugger.service.ErrorAnalyticsService;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    private final ErrorAnalyticsService analyticsService;
    private final UserRepository userRepository;

    public AnalyticsController(ErrorAnalyticsService analyticsService,
                               UserRepository userRepository) {
        this.analyticsService = analyticsService;
        this.userRepository = userRepository;
    }

    @GetMapping("/my")
    public Map<String, Object> getMyAnalytics() {

        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository
                .findByUsername(username)
                .orElseThrow();

        return analyticsService.getUserErrorSummary(user);
    }
}