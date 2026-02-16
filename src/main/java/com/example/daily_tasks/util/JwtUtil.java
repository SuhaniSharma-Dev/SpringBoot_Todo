package com.example.daily_tasks.util;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {

    public String extractUsername(String token) {
        // logic
        return "username";
    }

    public boolean validateToken(String token) {
        return true;
    }
}
