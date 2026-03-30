package com.example.fluxo_ages_2.professores.controller;

import com.example.fluxo_ages_2.professores.dto.LoginDTO;
import com.example.fluxo_ages_2.professores.dto.RegisterDTO;
import com.example.fluxo_ages_2.professores.dto.TokenDTO;
import com.example.fluxo_ages_2.professores.entity.UserEntity;
import com.example.fluxo_ages_2.professores.enums.UserRole;
import com.example.fluxo_ages_2.professores.service.TokenService;
import com.example.fluxo_ages_2.professores.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private UserService userService;
    private AuthenticationManager authenticatorManager;
    private TokenService tokenService;

    @Autowired
    public AuthController(AuthenticationManager authenticatorManager, TokenService tokenService, UserService userService) {
        this.authenticatorManager = authenticatorManager;
        this.tokenService = tokenService;
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity login(@RequestBody @Valid LoginDTO loginDTO) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(loginDTO.getUsername(), loginDTO.getPassword());

        Authentication auth = this.authenticatorManager.authenticate(usernamePassword);

        String token = this.tokenService.generateToken((UserEntity) Objects.requireNonNull(auth.getPrincipal()));

        return ResponseEntity.ok(new TokenDTO(token));
    }

    @PostMapping("/refresh")
    public ResponseEntity refreshToken() {
        return ResponseEntity.ok("Token atualizado com sucesso");
    }

    @PostMapping("/logout")
    public ResponseEntity logout() {
        return ResponseEntity.ok("Logout realizado com sucesso");
    }

    @PostMapping("/register")
    public ResponseEntity<TokenDTO> register(@RequestBody @Valid RegisterDTO data) {
        if (this.userService.findByUsername(data.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().build();
        }
        String encryptedPassword = new BCryptPasswordEncoder().encode(data.getPassword());
        UserEntity newUser = new UserEntity(data.getUsername(), encryptedPassword, UserRole.TEACHER);
        this.userService.save(newUser);

        return ResponseEntity.ok().build();
    }
}
