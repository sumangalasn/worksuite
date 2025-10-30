package com.worksuite.entity;
import jakarta.persistence.*;
@Entity public class Employee { @Id @GeneratedValue private Long id; private String name; private String email; public Long getId(){return id;} public void setId(Long id){this.id=id;} public String getName(){return name;} public void setName(String n){this.name=n;} public String getEmail(){return email;} public void setEmail(String e){this.email=e;} }
