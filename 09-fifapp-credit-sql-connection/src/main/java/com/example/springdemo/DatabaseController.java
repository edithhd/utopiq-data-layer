package com.example.springdemo;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class DatabaseController {
    private final JdbcTemplate jdbcTemplate;

    public DatabaseController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/api/database/ping")
    public DatabaseStatus pingDatabase() {
        String databaseName = jdbcTemplate.queryForObject("select current_database()", String.class);
        return new DatabaseStatus(true, databaseName, "PostgreSQL connection is OK.");
    }
    
}
