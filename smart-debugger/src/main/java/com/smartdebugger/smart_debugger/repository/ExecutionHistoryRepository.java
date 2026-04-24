package com.smartdebugger.smart_debugger.repository;

import com.smartdebugger.smart_debugger.model.ExecutionHistory;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ExecutionHistoryRepository
        extends JpaRepository<ExecutionHistory, Long> {

    // ✅ Get history by user (LATEST FIRST)
    List<ExecutionHistory> findByUserIdOrderByExecutedAtDesc(Long userId);

    // ✅ (Optional) If you still need old method somewhere
    List<ExecutionHistory> findByUserId(Long userId);

    // ✅ Analytics: count errors by type
    @Query("SELECT e.errorType, COUNT(e) FROM ExecutionHistory e WHERE e.user.id = :userId GROUP BY e.errorType")
    List<Object[]> countErrorsByUser(@Param("userId") Long userId);
}