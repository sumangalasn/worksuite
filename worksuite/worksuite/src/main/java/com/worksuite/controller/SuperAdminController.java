package com.worksuite.controller;

import com.worksuite.dto.response.MessageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/superadmin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('SUPER_ADMIN')")
public class SuperAdminController {
    
    @GetMapping("/dashboard")
    public ResponseEntity<MessageResponse> getDashboard() {
        return ResponseEntity.ok(new MessageResponse("Super Admin Dashboard", true));
    }
    
    @GetMapping("/companies")
    public ResponseEntity<MessageResponse> getAllCompanies() {
        return ResponseEntity.ok(new MessageResponse("List of all companies", true));
    }
    
    @GetMapping("/packages")
    public ResponseEntity<MessageResponse> getAllPackages() {
        return ResponseEntity.ok(new MessageResponse("List of all packages", true));
    }
    
    @GetMapping("/settings")
    public ResponseEntity<MessageResponse> getGlobalSettings() {
        return ResponseEntity.ok(new MessageResponse("Global settings", true));
    }
}