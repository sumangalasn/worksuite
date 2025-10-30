package com.worksuite.controller;

import com.worksuite.dto.response.MessageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'EMPLOYEE')")
public class EmployeeController {
    
    @GetMapping("/dashboard")
    public ResponseEntity<MessageResponse> getDashboard(Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(new MessageResponse("Employee Dashboard for: " + email, true));
    }
    
    @GetMapping("/projects")
    public ResponseEntity<MessageResponse> getMyProjects(Authentication authentication) {
        return ResponseEntity.ok(new MessageResponse("Employee's assigned projects", true));
    }
    
    @GetMapping("/tasks")
    public ResponseEntity<MessageResponse> getMyTasks(Authentication authentication) {
        return ResponseEntity.ok(new MessageResponse("Employee's assigned tasks", true));
    }
    
    @GetMapping("/attendance")
    public ResponseEntity<MessageResponse> getMyAttendance(Authentication authentication) {
        return ResponseEntity.ok(new MessageResponse("Employee's attendance records", true));
    }
    
    @GetMapping("/timelogs")
    public ResponseEntity<MessageResponse> getMyTimeLogs(Authentication authentication) {
        return ResponseEntity.ok(new MessageResponse("Employee's time logs", true));
    }
    
    @PostMapping("/attendance/mark")
    public ResponseEntity<MessageResponse> markAttendance(Authentication authentication) {
        return ResponseEntity.ok(new MessageResponse("Attendance marked successfully", true));
    }
}
