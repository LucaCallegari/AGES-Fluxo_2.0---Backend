package com.example.fluxo_ages_2.professores.service;

import com.example.fluxo_ages_2.professores.entity.UserEntity;
import com.example.fluxo_ages_2.professores.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<UserEntity> findByUsername(String email) {
        return userRepository.findByUsername(email);
    }

    public UserEntity save(UserEntity user) {
        return userRepository.save(user);
    }
}
