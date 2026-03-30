package com.example.fluxo_ages_2.professores.repository;

import com.example.fluxo_ages_2.professores.entity.GradeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GradeRepository extends JpaRepository<GradeEntity, Long> {
}
