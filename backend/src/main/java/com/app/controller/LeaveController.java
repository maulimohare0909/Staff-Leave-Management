package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.app.service.LeaveService;
import com.app.entity.LeaveRequest;
import java.util.List;

@RestController
@RequestMapping("/api/leaves")
public class LeaveController {
    @Autowired private LeaveService service;

    @PostMapping("/apply")
    public LeaveRequest apply(@RequestBody LeaveRequest lr){ return service.applyLeave(lr); }

    @GetMapping("/user/{userId}")
    public List<LeaveRequest> userLeaves(@PathVariable Long userId){ return service.getUserLeaves(userId); }

    @GetMapping("/all")
    public List<LeaveRequest> allLeaves(){ return service.getAllLeaves(); }

    @PutMapping("/approve/{id}")
    public LeaveRequest approve(@PathVariable Long id, @RequestBody Comment c){ return service.approve(id, c.comment); }

    @PutMapping("/reject/{id}")
    public LeaveRequest reject(@PathVariable Long id, @RequestBody Comment c){ return service.reject(id, c.comment); }

    static class Comment{ public String comment; }
}
