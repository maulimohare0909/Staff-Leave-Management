package com.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.app.entity.LeaveRequest;
import java.util.List;

public interface LeaveRepository extends JpaRepository<LeaveRequest, Long> {
    List<LeaveRequest> findByUserId(Long userId);
}
