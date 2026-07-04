package com.campusconnect.application.auth.service;

import com.campusconnect.application.auth.dto.LoginRequest;
import com.campusconnect.application.auth.dto.RegisterRequest;
import com.campusconnect.infrastructure.persistence.entity.Role;
import com.campusconnect.infrastructure.persistence.entity.User;
import com.campusconnect.infrastructure.persistence.repository.RefreshTokenRepository;
import com.campusconnect.infrastructure.persistence.repository.RoleRepository;
import com.campusconnect.infrastructure.persistence.repository.UserRepository;
import com.campusconnect.infrastructure.security.jwt.JwtService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock
    private UserRepository userRepository;
    @Mock
    private RoleRepository roleRepository;
    @Mock
    private RefreshTokenRepository refreshTokenRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private AuthenticationManager authenticationManager;
    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthServiceImpl authService;

    @Test
    void registerShouldReturnResponse() {
        RegisterRequest request = new RegisterRequest();
        request.setUsername("student1");
        request.setEmail("student1@example.com");
        request.setPassword("password123");
        request.setFirstName("Student");
        request.setLastName("One");

        Role role = new Role();
        role.setName(Role.RoleName.STUDENT);

        User user = new User();
        user.setUsername("student1");
        user.setEmail("student1@example.com");
        user.setPasswordHash("hashed");
        user.setRoles(Set.of(role));

        when(userRepository.existsByUsername(any())).thenReturn(false);
        when(userRepository.existsByEmail(any())).thenReturn(false);
        when(roleRepository.findByName(Role.RoleName.STUDENT)).thenReturn(Optional.of(role));
        when(passwordEncoder.encode(any())).thenReturn("hashed");
        when(userRepository.save(any(User.class))).thenReturn(user);
        when(jwtService.generateToken(any())).thenReturn("access-token");
        when(jwtService.generateRefreshToken(any())).thenReturn("refresh-token");

        var response = authService.register(request);

        assertNotNull(response);
    }

    @Test
    void loginShouldReturnResponse() {
        LoginRequest request = new LoginRequest();
        request.setUsername("student1");
        request.setPassword("password123");

        User user = new User();
        user.setUsername("student1");
        user.setEmail("student1@example.com");
        user.setPasswordHash("hashed");

        when(userRepository.findByUsernameOrEmail(any(), any())).thenReturn(Optional.of(user));
        when(jwtService.generateToken(any())).thenReturn("access-token");
        when(jwtService.generateRefreshToken(any())).thenReturn("refresh-token");

        var response = authService.login(request);

        assertNotNull(response);
    }
}
