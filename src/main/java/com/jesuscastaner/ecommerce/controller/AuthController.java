package com.jesuscastaner.ecommerce.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    @GetMapping("/check")
    public ResponseEntity<Map<String, Object>> checkAdmin(Authentication auth) {
        if (auth == null) {
            return ResponseEntity.status(401).body(Map.of("authenticated", false));
        }

        boolean isAdmin = auth.getAuthorities().stream()
            .map(GrantedAuthority::getAuthority)
            .anyMatch(role -> role.equals("ROLE_ADMIN"));

        if (isAdmin) {
            return ResponseEntity.ok(Map.of(
                "authenticated", true,
                "username", auth.getName(),
                "roles", auth.getAuthorities()
            ));
        } else {
            return ResponseEntity.status(403).body(Map.of("authenticated", false));
        }
    }
}
