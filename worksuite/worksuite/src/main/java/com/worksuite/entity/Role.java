package com.worksuite.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "roles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Role {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Enumerated(EnumType.STRING)
    @Column(length = 20, unique = true, nullable = false)
    private ERole name;
    
    @Column(length = 500)
    private String description;
    
    public Role(ERole name) {
        this.name = name;
    }
    
    public enum ERole {
        ROLE_SUPER_ADMIN,
        ROLE_ADMIN,
        ROLE_EMPLOYEE,
        ROLE_CLIENT
    }
}