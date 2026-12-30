package com.example.identity.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false, length = 60)
    private String password;

    @Column(nullable = false, length = 20)
    private String role;

    protected User() {
    }

    public User(String username, String passwordHash) {
        this.username = username;
        this.password = passwordHash;
        this.role = "USER";
    }

    public UUID getId() { return id; }
    public String getUsername() { return username; }
    @JsonIgnore
    public String getPassword() { return password; }
    public String getRole() { return role; }
}
