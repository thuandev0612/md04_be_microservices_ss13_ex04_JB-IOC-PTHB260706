package com.example.identity.service;

import com.example.identity.dto.LoginRequest;
import com.example.identity.dto.RegisterRequest;
import com.example.identity.dto.UserResponse;
import com.example.identity.entity.User;
import com.example.identity.repository.UserRepository;
import com.example.identity.util.JwtUtil;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;
    private final String dummyHash;

    public AuthService(UserRepository users, PasswordEncoder encoder, JwtUtil jwtUtil) {
        this.users = users;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
        this.dummyHash = encoder.encode(UUID.randomUUID().toString());
    }

    public UserResponse register(RegisterRequest request) {
        if (request.password().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Mật khẩu vượt quá 72 byte");
        }
        String hash = encoder.encode(request.password());
        User saved = users.save(new User(request.username().strip(), hash));
        return new UserResponse(saved.getId(), saved.getUsername(), saved.getRole());
    }

    public String login(LoginRequest request) {
        String username = request.username();
        String password = request.password();
        if (username == null || username.isBlank() || password == null || password.isBlank()
                || password.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new BadCredentialsException("Bad credentials");
        }

        Optional<User> user = users.findByUsername(username.strip());
        // Vẫn chạy BCrypt khi tài khoản không tồn tại.
        String hash = user.map(User::getPassword).orElse(dummyHash);
        if (!encoder.matches(password, hash) || user.isEmpty()) {
            throw new BadCredentialsException("Bad credentials");
        }
        return jwtUtil.generateToken(user.get());
    }
}
