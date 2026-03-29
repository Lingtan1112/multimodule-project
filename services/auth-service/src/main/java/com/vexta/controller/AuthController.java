package com.vexta.controller;

import com.vexta.request.LoginRequest;
import com.vexta.response.LoginResponse;
import com.vexta.util.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) throws Exception {

        if ("admin".equals(request.getUsername()) &&
                "password".equals(request.getPassword())) {

            String token = JwtUtil.generateToken(request.getUsername());

            long expiresIn = JwtUtil.getExpirationTime();
            long issuedAt = System.currentTimeMillis();

            LoginResponse response = new LoginResponse(
                    token,
                    "Bearer",
                    expiresIn,
                    issuedAt,
                    request.getUsername()
            );

            return ResponseEntity.ok(response);
        }
        throw new Exception("Invalid username or password");
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestHeader("Authorization") String token) {
        return ResponseEntity.ok("Logged out successfully");
    }

}