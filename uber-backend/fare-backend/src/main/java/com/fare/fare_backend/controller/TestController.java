package com.fare.fare_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.sql.DataSource;
import java.sql.SQLException;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @Autowired
    private DataSource dataSource;

    @GetMapping
    public String testDB() throws SQLException {
        return "✅ DB Connected: " + dataSource.getConnection().getCatalog();
    }
}
