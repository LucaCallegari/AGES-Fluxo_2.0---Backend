package com.example.fluxo_ages_2.professores.controller;

import com.example.fluxo_ages_2.professores.dto.LoginDTO;
import com.example.fluxo_ages_2.professores.dto.RegisterDTO;
import com.example.fluxo_ages_2.professores.dto.TokenDTO;
import com.example.fluxo_ages_2.professores.entity.UserEntity;
import com.example.fluxo_ages_2.professores.enums.UserRole;
import com.example.fluxo_ages_2.professores.service.TokenService;
import com.example.fluxo_ages_2.professores.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@SuppressWarnings("unchecked")
class AuthControllerTest {

    @Mock(strictness = Mock.Strictness.LENIENT)
    private AuthenticationManager authenticatorManager;

    @Mock(strictness = Mock.Strictness.LENIENT)
    private TokenService tokenService;

    @Mock(strictness = Mock.Strictness.LENIENT)
    private UserService userService;

    @Mock(strictness = Mock.Strictness.LENIENT)
    private Authentication authentication;

    @InjectMocks
    private AuthController authController;

    private LoginDTO loginDTO;
    private RegisterDTO registerDTO;
    private UserEntity userEntity;

    @BeforeEach
    void setUp() {
        loginDTO = new LoginDTO("testuser", "password123");
        registerDTO = new RegisterDTO("newuser", "newpassword123", UserRole.TEACHER);
        userEntity = new UserEntity("testuser", "password123", UserRole.TEACHER);
    }

    @Test
    void login() {
        String expectedToken = "jwt-token-value";
        when(authenticatorManager.authenticate(any())).thenReturn(authentication);
        when(authentication.getPrincipal()).thenReturn(userEntity);
        when(tokenService.generateToken(userEntity)).thenReturn(expectedToken);

        ResponseEntity<TokenDTO> response = authController.login(loginDTO);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertInstanceOf(TokenDTO.class, response.getBody());
        TokenDTO tokenDTO = response.getBody();
        assertEquals(expectedToken, tokenDTO.getToken());

        verify(authenticatorManager, times(1)).authenticate(any());
        verify(tokenService, times(1)).generateToken(userEntity);
    }

    @Test
    void loginWithInvalidCredentials() {
        when(authenticatorManager.authenticate(any())).thenThrow(new RuntimeException("Invalid credentials"));

        assertThrows(RuntimeException.class, () -> authController.login(loginDTO));
        verify(authenticatorManager, times(1)).authenticate(any());
    }

    @Test
    void refreshToken() {
        ResponseEntity<String> response = authController.refreshToken();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Token atualizado com sucesso", response.getBody());
    }

    @Test
    void logout() {
        ResponseEntity<String> response = authController.logout();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Logout realizado com sucesso", response.getBody());
    }

    @Test
    void register() {
        when(userService.findByUsername("newuser")).thenReturn(Optional.empty());
        when(userService.save(any(UserEntity.class))).thenReturn(userEntity);

        ResponseEntity<TokenDTO> response = authController.register(registerDTO);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(userService, times(1)).findByUsername("newuser");
        verify(userService, times(1)).save(any(UserEntity.class));
    }

    @Test
    void registerWithExistingUsername() {
        when(userService.findByUsername("newuser")).thenReturn(Optional.of(userEntity));

        ResponseEntity<TokenDTO> response = authController.register(registerDTO);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        verify(userService, times(1)).findByUsername("newuser");
        verify(userService, never()).save(any(UserEntity.class));
    }
}