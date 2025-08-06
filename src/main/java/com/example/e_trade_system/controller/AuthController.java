package com.example.e_trade_system.controller;




import com.example.e_trade_system.dto.AvailabilityResponse;
import com.example.e_trade_system.dto.UserLoginDto;
import com.example.e_trade_system.dto.UserRegistrationDto;
import com.example.e_trade_system.dto.UserResponseDto;
import com.example.e_trade_system.entity.JWTResponse;
import com.example.e_trade_system.exception.ApiResponse;
import com.example.e_trade_system.security.JwtUtil;
import com.example.e_trade_system.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager; //Xeta

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody UserRegistrationDto registrationDto) {
        try {
            UserResponseDto user = userService.registerUser(registrationDto);
            ApiResponse response = new ApiResponse(true, "İstifadəçi uğurla qeydiyyatdan keçdi", user);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            ApiResponse response = new ApiResponse(false, "Qeydiyyat uğursuz oldu: " + e.getMessage(), null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@Valid @RequestBody UserLoginDto loginDto) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginDto.getUsernameOrEmail(),
                            loginDto.getPassword()
                    )
            );

            String token = jwtUtil.generateToken(authentication);
            String username = authentication.getName();
            UserResponseDto user = userService.getUserByUsername(username);

            JWTResponse jwtResponse = new JWTResponse(user, token);
            ApiResponse response = new ApiResponse(true, "Giriş uğurludur", jwtResponse);
            return ResponseEntity.ok(response);

        } catch (AuthenticationException e) {
            ApiResponse response = new ApiResponse(false, "Yanlış istifadəçi adı və ya şifrə", null);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        } catch (Exception e) {
            ApiResponse response = new ApiResponse(false, "Giriş zamanı xəta baş verdi: " + e.getMessage(), null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/validate")
    public ResponseEntity<?> validateToken(@RequestHeader("Authorization") String token) {
        try {
            if (token != null && token.startsWith("Bearer ")) {
                token = token.substring(7);
            }

            boolean isValid = jwtUtil.validateToken(token);

            if (isValid) {
                String username = jwtUtil.getUsernameFromToken(token);
                UserResponseDto user = userService.getUserByUsername(username);
                ApiResponse response = new ApiResponse(true, "Token etibarlıdır", user);
                return ResponseEntity.ok(response);
            } else {
                ApiResponse response = new ApiResponse(false, "Etibarsız token", null);
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
            }

        } catch (Exception e) {
            ApiResponse response = new ApiResponse(false, "Token yoxlanışı xətası: " + e.getMessage(), null);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }

    @GetMapping("/check-availability")
    public ResponseEntity<?> checkAvailability(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String email) {

        try {
            AvailabilityResponse availability = new AvailabilityResponse();

            if (username != null) {
                availability.setUsernameAvailable(!userService.existsByUsername(username));
            }

            if (email != null) {
                availability.setEmailAvailable(!userService.existsByEmail(email));
            }

            ApiResponse response = new ApiResponse(true, "Müsaitlik yoxlanışı tamamlandı", availability);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            ApiResponse response = new ApiResponse(false, "Yoxlama zamanı xəta baş verdi: " + e.getMessage(), null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}

