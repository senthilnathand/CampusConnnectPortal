package com.campusconnect.application.auth.service;

import com.campusconnect.application.auth.dto.AuthResponse;
import com.campusconnect.application.auth.dto.LoginRequest;
import com.campusconnect.application.auth.dto.RefreshTokenRequest;
import com.campusconnect.application.auth.dto.RegisterRequest;
import com.campusconnect.infrastructure.persistence.entity.RefreshToken;
import com.campusconnect.infrastructure.persistence.entity.Role;
import com.campusconnect.infrastructure.persistence.entity.User;
import com.campusconnect.infrastructure.persistence.repository.RefreshTokenRepository;
import com.campusconnect.infrastructure.persistence.repository.RoleRepository;
import com.campusconnect.infrastructure.persistence.repository.UserRepository;
import com.campusconnect.infrastructure.security.jwt.JwtService;
import com.campusconnect.shared.api.ApiResponse;
import com.campusconnect.shared.exception.BusinessException;
import java.time.Instant;
import java.util.Set;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    @Transactional
    public ApiResponse<AuthResponse> register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BusinessException("Username already exists");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Email already exists");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setStatus("ACTIVE");

        Role studentRole = roleRepository.findByName(Role.RoleName.STUDENT)
                .orElseThrow(() -> new BusinessException("Default role not found"));
        user.setRoles(Set.of(studentRole));

        User savedUser = userRepository.save(user);
        String accessToken = jwtService.generateToken(org.springframework.security.core.userdetails.User.builder()
                .username(savedUser.getUsername())
                .password(savedUser.getPasswordHash())
                .authorities(savedUser.getRoles().stream()
                        .map(role -> role.getName().name())
                        .map(org.springframework.security.core.authority.SimpleGrantedAuthority::new)
                        .toList())
                .build());
        String refreshToken = jwtService.generateRefreshToken(org.springframework.security.core.userdetails.User.builder()
                .username(savedUser.getUsername())
                .password(savedUser.getPasswordHash())
                .authorities(savedUser.getRoles().stream()
                        .map(role -> role.getName().name())
                        .map(org.springframework.security.core.authority.SimpleGrantedAuthority::new)
                        .toList())
                .build());

        RefreshToken entity = new RefreshToken();
        entity.setToken(refreshToken);
        entity.setExpiryDate(Instant.now().plusSeconds(60 * 60 * 24 * 7));
        entity.setUser(savedUser);
        refreshTokenRepository.save(entity);

        return ApiResponse.success("User registered successfully", AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .username(savedUser.getUsername())
                .email(savedUser.getEmail())
                .build());
    }

    @Override
    @Transactional
    public ApiResponse<AuthResponse> login(LoginRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        User user = userRepository.findByUsernameOrEmail(request.getUsername(), request.getUsername())
                .orElseThrow(() -> new BusinessException("Invalid credentials"));

        String accessToken = jwtService.generateToken(org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPasswordHash())
                .authorities(user.getRoles().stream()
                        .map(role -> role.getName().name())
                        .map(org.springframework.security.core.authority.SimpleGrantedAuthority::new)
                        .toList())
                .build());
        String refreshToken = jwtService.generateRefreshToken(org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPasswordHash())
                .authorities(user.getRoles().stream()
                        .map(role -> role.getName().name())
                        .map(org.springframework.security.core.authority.SimpleGrantedAuthority::new)
                        .toList())
                .build());

        RefreshToken entity = new RefreshToken();
        entity.setToken(refreshToken);
        entity.setExpiryDate(Instant.now().plusSeconds(60 * 60 * 24 * 7));
        entity.setUser(user);
        refreshTokenRepository.save(entity);

        return ApiResponse.success("Login successful", AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .username(user.getUsername())
                .email(user.getEmail())
                .build());
    }

    @Override
    @Transactional
    public ApiResponse<AuthResponse> refreshToken(RefreshTokenRequest request) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(request.getRefreshToken())
                .orElseThrow(() -> new BusinessException("Refresh token not found"));
        if (refreshToken.isRevoked() || refreshToken.getExpiryDate().isBefore(Instant.now())) {
            throw new BusinessException("Refresh token expired or revoked");
        }
        User user = refreshToken.getUser();
        String accessToken = jwtService.generateToken(org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPasswordHash())
                .authorities(user.getRoles().stream()
                        .map(role -> role.getName().name())
                        .map(org.springframework.security.core.authority.SimpleGrantedAuthority::new)
                        .toList())
                .build());
        return ApiResponse.success("Token refreshed", AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(request.getRefreshToken())
                .username(user.getUsername())
                .email(user.getEmail())
                .build());
    }

    @Override
    @Transactional
    public ApiResponse<Void> logout(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new BusinessException("User not found"));
        refreshTokenRepository.deleteByUser(user);
        return ApiResponse.success("Logged out successfully", null);
    }
}
