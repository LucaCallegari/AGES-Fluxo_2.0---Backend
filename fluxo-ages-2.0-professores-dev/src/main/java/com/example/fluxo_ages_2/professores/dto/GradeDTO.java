package com.example.fluxo_ages_2.professores.dto;

import com.example.fluxo_ages_2.professores.entity.StudentEntity;
import com.example.fluxo_ages_2.professores.enums.GradeType;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class GradeDTO {
    private BigDecimal value;
    private GradeType type;
    private StudentEntity student;
}
