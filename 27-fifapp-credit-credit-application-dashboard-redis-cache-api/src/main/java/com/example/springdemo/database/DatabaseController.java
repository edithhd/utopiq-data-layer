package com.example.springdemo.database;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.RestController;

import com.example.springdemo.common.DatabaseCustomerRow;

import org.springframework.web.bind.annotation.GetMapping;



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

    @GetMapping("/api/database/schema")
    public DatabaseSchemaStatus getDatabaseSchema() {
        // jdbcTemplate.execute("CREATE SCHEMA IF NOT EXISTS flyway_training");
        List<String> tables = jdbcTemplate.queryForList(
            """
            select table_name
            from information_schema.tables
            where table_schema = 'flyway_training'
            order by table_name        
            """,
            String.class
        );

        return new DatabaseSchemaStatus(
            "flyway_training",
            tables,
            "Flyway migration has prepared the database schema."
        );
    }

    @GetMapping("/api/database/customers")
    public List<DatabaseCustomerRow> getDatabaseCustomers() {
        return jdbcTemplate.query(
            """
            select id, full_name, phone_number, email
            from flyway_training.customers
            order by id        
            """,
            (rs, rowNum) -> new DatabaseCustomerRow(
                rs.getLong("id"),
                rs.getString("full_name"),
                rs.getString("phone_number"),
                rs.getString("email")
            )
            );
        
    }
    
    
}
