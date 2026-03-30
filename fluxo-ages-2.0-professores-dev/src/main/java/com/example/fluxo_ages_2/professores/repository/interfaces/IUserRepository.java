package com.example.fluxo_ages_2.professores.repository.interfaces;

import com.example.fluxo_ages_2.professores.entity.UserEntity;

import java.util.Optional;

public interface IUserRepository {
    Optional<UserEntity> findByUsername(String email);
    UserEntity save(UserEntity user);
}
