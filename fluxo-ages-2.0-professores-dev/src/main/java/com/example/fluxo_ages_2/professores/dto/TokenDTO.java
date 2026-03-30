package com.example.fluxo_ages_2.professores.dto;

import lombok.Getter;

@Getter
public class TokenDTO {
    private String token;

    public TokenDTO(String token) {
        this.token = token;
    }
}
