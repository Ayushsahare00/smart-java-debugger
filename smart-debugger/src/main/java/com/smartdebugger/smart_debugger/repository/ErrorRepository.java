package com.smartdebugger.smart_debugger.repository;

import com.smartdebugger.smart_debugger.model.Error;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ErrorRepository extends JpaRepository<Error, Long> {

    // Count total errors for a user
    long countByUserId(Long userId);

    // Count errors grouped by type
    @Query("SELECT e.type, COUNT(e) FROM Error e WHERE e.userId = :userId GROUP BY e.type")
    List<Object[]> countErrorsByType(@Param("userId") Long userId);
}