package com.example.fluxo_ages_2.professores.repository.interfaces;

import com.example.fluxo_ages_2.professores.entity.UserEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface IUserRepositoryJPA extends CrudRepository<UserEntity, Long> {
    Optional<UserEntity> findByUsername(String email);
    UserEntity save(UserEntity user);
}
