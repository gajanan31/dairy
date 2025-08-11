package com.vishal.dairy.security.controller;

import com.vishal.dairy.security.dto.AuthDto;
import com.vishal.dairy.security.dto.AuthResponseDto;
import com.vishal.dairy.security.service.UserMasterService;
import com.vishal.dairy.security.utility.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class UserMasterController {
    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private UserMasterService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    PasswordEncoder passwordEncoder;

    @GetMapping("/test")
    public String test(){
        return "Application is up!!!";

    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthDto request) {
        System.out.println("Encrpted password" +passwordEncoder.encode(request.getPassword()));

        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );
        UserDetails userDetails = userService.loadUserByUsername(request.getUsername());
        String token = jwtUtil.generateToken(userDetails);

        return ResponseEntity.ok(new AuthResponseDto(token, userDetails.getUsername(), userDetails.getAuthorities()));
    }
}
