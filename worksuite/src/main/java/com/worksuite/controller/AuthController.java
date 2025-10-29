package com.worksuite.controller;
import com.worksuite.config.JwtTokenProvider;
import com.worksuite.dto.request.LoginRequest;
import com.worksuite.dto.request.SignupRequest;
import com.worksuite.dto.response.JwtResponse;
import com.worksuite.dto.response.MessageResponse;
import com.worksuite.entity.Role;
import com.worksuite.entity.User;
import com.worksuite.repository.RoleRepository;
import com.worksuite.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.HashSet; import java.util.Set;
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final JwtTokenProvider tokenProvider; private final UserRepository userRepo; private final RoleRepository roleRepo; private final PasswordEncoder encoder;
    public AuthController(JwtTokenProvider tokenProvider, UserRepository userRepo, RoleRepository roleRepo, PasswordEncoder encoder){
        this.tokenProvider = tokenProvider; this.userRepo = userRepo; this.roleRepo = roleRepo; this.encoder = encoder;
    }
    @PostMapping("/login") public ResponseEntity<?> login(@RequestBody LoginRequest req){
        return userRepo.findByEmail(req.getEmail()).map(u -> {
            if(!encoder.matches(req.getPassword(), u.getPassword())) return ResponseEntity.badRequest().body(new MessageResponse("Invalid credentials"));
            return ResponseEntity.ok(new JwtResponse(tokenProvider.generateToken(u.getEmail())));
        }).orElseGet(() -> ResponseEntity.badRequest().body(new MessageResponse("User not found")));
    }
    @PostMapping("/signup") public ResponseEntity<?> signup(@RequestBody SignupRequest req){
        if(userRepo.findByEmail(req.getEmail()).isPresent()) return ResponseEntity.badRequest().body(new MessageResponse("Email exists"));
        User u = new User(); u.setEmail(req.getEmail()); u.setPassword(encoder.encode(req.getPassword()));
        Set<Role> roles = new HashSet<>();
        if(req.getRoles()!=null){ for(String r: req.getRoles()){ roleRepo.findByName(r).ifPresent(roles::add); } }
        u.setRoles(roles);
        userRepo.save(u);
        return ResponseEntity.ok(new MessageResponse("registered")); 
    }
}
