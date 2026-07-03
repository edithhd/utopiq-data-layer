package com.example.springdemo.database;

public record DatabaseConnectionHoldResponse (
    String message,
        long durationMs,
        String connectionDescription,
        DatabasePoolStatus poolStatusWhileHeld
) {
    
}
