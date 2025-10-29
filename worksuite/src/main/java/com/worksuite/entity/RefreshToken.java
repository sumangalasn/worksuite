package com.worksuite.entity;
import jakarta.persistence.*;
import java.time.Instant;
@Entity public class RefreshToken { @Id @GeneratedValue private Long id; private String token; private Instant expiryDate; @ManyToOne private User user; public Long getId(){return id;} public void setId(Long id){this.id=id;} public String getToken(){return token;} public void setToken(String t){this.token=t;} public Instant getExpiryDate(){return expiryDate;} public void setExpiryDate(Instant i){this.expiryDate=i;} public User getUser(){return user;} public void setUser(User u){this.user=u;} }
