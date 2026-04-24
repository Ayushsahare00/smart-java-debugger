package com.smartdebugger.smart_debugger.controller;

import com.smartdebugger.smart_debugger.model.ExecutionHistory;
import com.smartdebugger.smart_debugger.model.User;
import com.smartdebugger.smart_debugger.repository.ExecutionHistoryRepository;
import com.smartdebugger.smart_debugger.repository.UserRepository;
import com.smartdebugger.smart_debugger.service.ErrorAnalyticsService;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/history")
@CrossOrigin(origins = "*")
public class HistoryController {

    private final ExecutionHistoryRepository historyRepository;
    private final UserRepository userRepository;
    private final ErrorAnalyticsService analyticsService;

    public HistoryController(ExecutionHistoryRepository historyRepository,
                             UserRepository userRepository,
                             ErrorAnalyticsService analyticsService) {
        this.historyRepository = historyRepository;
        this.userRepository = userRepository;
        this.analyticsService = analyticsService;
    }

    // USER HISTORY (userId)
    @GetMapping("/{userId}")
    public List<ExecutionHistory> getHistoryByUserId(@PathVariable Long userId) {
        return historyRepository.findByUserIdOrderByExecutedAtDesc(userId);
    }

    //  USER HISTORY (username)
    @GetMapping("/my/{username}")
    public List<ExecutionHistory> getMyHistory(@PathVariable String username) {

        Long userId = userRepository
                .findByUsername(username)
                .orElseThrow()
                .getId();

        return historyRepository.findByUserIdOrderByExecutedAtDesc(userId);
    }

    //  FINAL SUMMARY WITH SMART SUGGESTION
    @GetMapping("/summary/{username}")
    public Map<String, Object> getSummary(@PathVariable String username) {

        User user = userRepository
                .findByUsername(username)
                .orElseThrow();

        //  CALL SERVICE (IMPORTANT)
        return analyticsService.getUserErrorSummary(user);
    }
}