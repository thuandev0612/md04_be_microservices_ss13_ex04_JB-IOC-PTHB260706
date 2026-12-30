package com.example.identity.controller;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {
    private final JdbcTemplate jdbc;

    public ProductController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public record Product(Long id, String name, BigDecimal price) {}

    @GetMapping("/api/products")
    public List<Product> products() {
        return jdbc.query("SELECT id, name, price FROM demo_products ORDER BY id",
                (rs, row) -> new Product(rs.getLong("id"), rs.getString("name"), rs.getBigDecimal("price")));
    }
}
