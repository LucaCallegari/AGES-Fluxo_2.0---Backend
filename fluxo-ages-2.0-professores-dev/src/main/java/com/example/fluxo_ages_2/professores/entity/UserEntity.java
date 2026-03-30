package com.example.fluxo_ages_2.professores.entity;

import com.example.fluxo_ages_2.professores.enums.UserRole;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
public class UserEntity implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private UserRole userRole;
    private String username;
    private String password;

    public UserEntity(String username, String password, UserRole userRole) {
        this.username = username;
        this.password = password;
        this.userRole = userRole;

    }

    public UserEntity() {

    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (userRole == UserRole.ADMIN) {
            return List.of(new SimpleGrantedAuthority( "ROLE_ADMIN"),
                    new SimpleGrantedAuthority("ROLE_STUDENT"),
                    new SimpleGrantedAuthority("ROLE_TEACHER"));
        }
        if (userRole == UserRole.STUDENT) {
            return List.of(
                    new SimpleGrantedAuthority("ROLE_STUDENT"));
        }
        if (userRole == UserRole.TEACHER) {
            return List.of(
                    new SimpleGrantedAuthority("ROLE_TEACHER"));
        }
        return List.of();
    }

    @Override
    public @Nullable String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        return this.username;
    }

}
