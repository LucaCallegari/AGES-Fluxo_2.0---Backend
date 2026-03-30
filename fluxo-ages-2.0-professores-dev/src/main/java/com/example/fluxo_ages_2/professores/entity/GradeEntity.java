package com.example.fluxo_ages_2.professores.entity;

import com.example.fluxo_ages_2.professores.enums.GradeType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "grades")
@AllArgsConstructor
@NoArgsConstructor
public class GradeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    @Column(precision = 5, scale = 2) //precision = quantidade de dígitos e scale = quantidade de dígitos decimais
    private BigDecimal value;
    @Enumerated(EnumType.STRING)
    private GradeType type;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private StudentEntity student;
}
