package com.example.e_trade_system.controller;

import com.example.e_trade_system.dto.UserLoginDto;
import com.example.e_trade_system.dto.UserRegistrationDto;
import com.example.e_trade_system.dto.UserResponseDto;
import com.example.e_trade_system.security.JwtUtil;
import com.example.e_trade_system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil; // JwtProvider yerine JwtUtil

    @PostMapping("/auth/register")
    public UserResponseDto register(@RequestBody UserRegistrationDto dto) {
        return userService.registerUser(dto);
    }

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody UserLoginDto dto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getUsernameOrEmail(), dto.getPassword())
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String token = jwtUtil.generateToken(authentication); // JwtUtil ile token üretimi
        return ResponseEntity.ok(token);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/users/all")
    public List<UserResponseDto> getAllUsers() {
        return userService.getAllActiveUsers();
    }

    @GetMapping("/users/me")
    public UserResponseDto getCurrentUser(Authentication authentication) {
        return userService.getUserByUsername(authentication.getName());
    }

    @PutMapping("/users/{id}")
    public UserResponseDto updateUser(@PathVariable Long id, @RequestBody UserRegistrationDto dto,
                                      Authentication authentication) {
        UserResponseDto current = userService.getUserByUsername(authentication.getName());
        if (current.getRole().equals("ADMIN") || (current.getRole().equals("SELLER") && current.getId().equals(id))) {
            return userService.updateUser(id, dto);
        } else {
            throw new RuntimeException("İcazəsiz giriş");
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/users/{id}/activate")
    public void activateUser(@PathVariable Long id) {
        userService.activateUser(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/users/{id}/deactivate")
    public void deactivateUser(@PathVariable Long id) {
        userService.deactivateUser(id);
    }
}
