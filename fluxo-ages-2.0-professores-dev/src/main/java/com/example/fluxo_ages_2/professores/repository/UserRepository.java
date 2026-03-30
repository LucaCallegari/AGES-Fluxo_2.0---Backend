package com.example.fluxo_ages_2.professores.repository;

import com.example.fluxo_ages_2.professores.entity.UserEntity;
import com.example.fluxo_ages_2.professores.repository.interfaces.IUserRepository;
import com.example.fluxo_ages_2.professores.repository.interfaces.IUserRepositoryJPA;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserRepository implements IUserRepository {

    private IUserRepositoryJPA repository;

    @Autowired
    public UserRepository(IUserRepositoryJPA repository) {
        this.repository = repository;
    }

    @Override
    public Optional<UserEntity> findByUsername(String username) {
        return repository.findByUsername(username);
    }

    @Override
    public UserEntity save(UserEntity user) {
        return repository.save(user);
    }
}
