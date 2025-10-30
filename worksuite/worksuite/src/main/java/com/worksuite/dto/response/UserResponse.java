// UserResponse.java
package com.worksuite.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String mobile;
    private Boolean isActive;
    private Boolean isVerified;
    private List<String> roles;
    private Long companyId;
    private String companyName;
    private LocalDateTime createdAt;
    private LocalDateTime lastLogin;
}