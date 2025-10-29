package com.worksuite.entity;
import jakarta.persistence.*;
@Entity public class Project { @Id @GeneratedValue private Long id; private String title; @ManyToOne private Company company; public Long getId(){return id;} public void setId(Long id){this.id=id;} public String getTitle(){return title;} public void setTitle(String t){this.title=t;} public Company getCompany(){return company;} public void setCompany(Company c){this.company=c;} }
