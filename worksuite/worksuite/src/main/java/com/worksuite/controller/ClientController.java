package com.worksuite.controller;

import com.worksuite.dto.response.MessageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/client")
@RequiredArgsConstructor
@PreAuthorize("hasRole('CLIENT')")
public class ClientController {
    
    @GetMapping("/dashboard")
    public ResponseEntity<MessageResponse> getDashboard(Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(new MessageResponse("Client Dashboard for: " + email, true));
    }
    
    @GetMapping("/projects")
    public ResponseEntity<MessageResponse> getMyProjects(Authentication authentication) {
        return ResponseEntity.ok(new MessageResponse("Client's projects", true));
    }
    
    @GetMapping("/invoices")
    public ResponseEntity<MessageResponse> getMyInvoices(Authentication authentication) {
        return ResponseEntity.ok(new MessageResponse("Client's invoices", true));
    }
    
    @GetMapping("/estimates")
    public ResponseEntity<MessageResponse> getMyEstimates(Authentication authentication) {
        return ResponseEntity.ok(new MessageResponse("Client's estimates", true));
    }
    
    @GetMapping("/tickets")
    public ResponseEntity<MessageResponse> getMyTickets(Authentication authentication) {
        return ResponseEntity.ok(new MessageResponse("Client's support tickets", true));
    }
    
    @PostMapping("/tickets")
    public ResponseEntity<MessageResponse> createTicket(Authentication authentication) {
        return ResponseEntity.ok(new MessageResponse("Ticket created successfully", true));
    }
    
    @GetMapping("/payments")
    public ResponseEntity<MessageResponse> getMyPayments(Authentication authentication) {
        return ResponseEntity.ok(new MessageResponse("Client's payment history", true));
    }
}