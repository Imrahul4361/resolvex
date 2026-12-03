package com.resolvex.auth;

import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@Transactional
@AutoConfigureMockMvc
public class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired private JdbcTemplate jdbc;
    @Autowired private PasswordEncoder encoder;
    private final String email = UUID.randomUUID() + "@example.invalid";
    private final String password = UUID.randomUUID().toString();

    @BeforeEach
    void createTestUser() {
        jdbc.update("INSERT INTO users (name, email, password_hash, role) VALUES (?, ?, ?, ?)",
                "Test User", email, encoder.encode(password), "ADMIN");
    }

    @Test
    public void testSuccessfulLogin() throws Exception {
        String loginJson = "{\"email\":\"" + email + "\", \"password\":\"" + password + "\"}";
        mockMvc.perform(post("/api/v1/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(loginJson))
                .andExpect(status().isOk());
    }

    @Test
    public void testLoginWrongPassword() throws Exception {
        String loginJson = "{\"email\":\"" + email + "\", \"password\":\"" + UUID.randomUUID() + "\"}";
        mockMvc.perform(post("/api/v1/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(loginJson))
                .andExpect(status().isUnauthorized());
    }
    
    @Test
    public void testLoginUnknownUser() throws Exception {
        String loginJson = "{\"email\":\"unknown@example.invalid\", \"password\":\"" + password + "\"}";
        mockMvc.perform(post("/api/v1/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(loginJson))
                .andExpect(status().isUnauthorized());
    }

    @Test
    public void testMissingJwt() throws Exception {
        mockMvc.perform(get("/api/v1/cases"))
                .andExpect(status().isForbidden()); // Access denied without valid token
    }
    
    @Test
    public void testInvalidJwt() throws Exception {
        mockMvc.perform(get("/api/v1/cases").header("Authorization", "Bearer invalid.token.here"))
                .andExpect(status().isForbidden());
    }
    
    @Test
    public void testRoleAuthorization() throws Exception {
        // Without setting a mock user, we expect forbidden for a secured route
        mockMvc.perform(get("/api/v1/cases/123e4567-e89b-12d3-a456-426614174000"))
                .andExpect(status().isForbidden());
    }
}
