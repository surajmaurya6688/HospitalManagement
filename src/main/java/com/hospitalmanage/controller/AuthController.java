package com.hospitalmanage.controller;

import com.hospitalmanage.dto.LoginDto;
import com.hospitalmanage.dto.LoginRequestDto;
import com.hospitalmanage.dto.LoginResponseDto;
import com.hospitalmanage.entity.User;
import com.hospitalmanage.repository.UserRepository;
import com.hospitalmanage.security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {	

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDto dto) {

        try {
            System.out.println("LOGIN REQUEST: " + dto.getEmail());

            User user = userRepository.findByEmail(dto.getEmail())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            System.out.println(
                    passwordEncoder.matches(dto.getPassword(), user.getPassword())
                );

            System.out.println("USER FOUND");

            if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
                throw new RuntimeException("Password mismatch");
            }

            System.out.println("PASSWORD MATCHED");

            String token = jwtUtil.generateToken(user.getEmail());

            System.out.println("TOKEN GENERATED");

            return ResponseEntity.ok(token);

        } catch (Exception e) {
            e.printStackTrace();   // 🔥 THIS LINE IS CRITICAL
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getMessage()); // TEMP: show real error
        }
    }

}




