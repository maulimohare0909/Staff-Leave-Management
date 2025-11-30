package com.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.app.repository.LeaveRepository;
import com.app.entity.LeaveRequest;
import java.util.List;
import java.time.temporal.ChronoUnit;

@Service
public class LeaveService {
    @Autowired private LeaveRepository repo;

    public LeaveRequest applyLeave(LeaveRequest lr){
        long days = ChronoUnit.DAYS.between(lr.getFromDate(), lr.getToDate()) + 1;
        lr.setDuration((int)days);
        lr.setStatus("PENDING");
        return repo.save(lr);
    }

    public List<LeaveRequest> getUserLeaves(Long userId){
        return repo.findByUserId(userId);
    }

    public List<LeaveRequest> getAllLeaves(){
        return repo.findAll();
    }

    public LeaveRequest approve(Long id, String adminComment){
        LeaveRequest lr = repo.findById(id).orElseThrow();
        lr.setStatus("APPROVED");
        lr.setAdminComment(adminComment);
        return repo.save(lr);
    }

    public LeaveRequest reject(Long id, String adminComment){
        LeaveRequest lr = repo.findById(id).orElseThrow();
        lr.setStatus("REJECTED");
        lr.setAdminComment(adminComment);
        return repo.save(lr);
    }
}
