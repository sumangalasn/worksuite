package com.worksuite.controller;

import com.worksuite.dto.response.MessageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
public class AdminController {
    
    @GetMapping("/dashboard")
    public ResponseEntity<MessageResponse> getDashboard() {
        return ResponseEntity.ok(new MessageResponse("Admin Dashboard", true));
    }
    
    @GetMapping("/projects")
    public ResponseEntity<MessageResponse> getAllProjects() {
        return ResponseEntity.ok(new MessageResponse("List of all projects", true));
    }
    
    @GetMapping("/employees")
    public ResponseEntity<MessageResponse> getAllEmployees() {
        return ResponseEntity.ok(new MessageResponse("List of all employees", true));
    }
    
    @GetMapping("/clients")
    public ResponseEntity<MessageResponse> getAllClients() {
        return ResponseEntity.ok(new MessageResponse("List of all clients", true));
    }
    
    @GetMapping("/tasks")
    public ResponseEntity<MessageResponse> getAllTasks() {
        return ResponseEntity.ok(new MessageResponse("List of all tasks", true));
    }
    
    @GetMapping("/invoices")
    public ResponseEntity<MessageResponse> getAllInvoices() {
        return ResponseEntity.ok(new MessageResponse("List of all invoices", true));
    }
    
    @GetMapping("/attendance")
    public ResponseEntity<MessageResponse> getAttendance() {
        return ResponseEntity.ok(new MessageResponse("Attendance records", true));
    }
}
