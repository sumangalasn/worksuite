package com.worksuite.dto.request;
import java.util.List;
public class SignupRequest { private String email; private String password; private List<String> roles; public String getEmail(){return email;} public void setEmail(String e){this.email=e;} public String getPassword(){return password;} public void setPassword(String p){this.password=p;} public List<String> getRoles(){return roles;} public void setRoles(List<String> r){this.roles=r;} }
