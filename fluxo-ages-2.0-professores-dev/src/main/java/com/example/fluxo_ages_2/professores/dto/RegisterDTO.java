package com.example.fluxo_ages_2.professores.dto;

import com.example.fluxo_ages_2.professores.enums.UserRole;
import lombok.Getter;

@Getter
public class RegisterDTO {
    private String username;
    private String password;
    private UserRole userRole;

    public RegisterDTO(String username, String password, UserRole userRole) {
        this.username = username;
        this.password = password;
        this.userRole = userRole;
    }
}
