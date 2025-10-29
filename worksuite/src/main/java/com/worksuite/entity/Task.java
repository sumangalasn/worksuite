package com.worksuite.entity;
import jakarta.persistence.*;
@Entity public class Task { @Id @GeneratedValue private Long id; private String name; @ManyToOne private Project project; public Long getId(){return id;} public void setId(Long id){this.id=id;} public String getName(){return name;} public void setName(String n){this.name=n;} public Project getProject(){return project;} public void setProject(Project p){this.project=p;} }
