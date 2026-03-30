package com.example.fluxo_ages_2.professores.mapper;

import com.example.fluxo_ages_2.professores.dto.GradeDTO;
import com.example.fluxo_ages_2.professores.entity.GradeEntity;

public class GradeMapper {

    public GradeEntity fromGradeDTOToGradeEntity(GradeDTO gradeDto) {
        GradeEntity gradeEntity = new GradeEntity();
        gradeEntity.setValue(gradeDto.getValue());
        gradeEntity.setType(gradeDto.getType());
        gradeEntity.setStudent(gradeDto.getStudent());
        return gradeEntity;
    }

    public GradeDTO fromGradeEntityToGradeDTO(GradeEntity gradeEntity) {
        GradeDTO gradeDto = new GradeDTO();
        gradeDto.setValue(gradeEntity.getValue());
        gradeDto.setType(gradeEntity.getType());
        gradeDto.setStudent(gradeEntity.getStudent());
        return gradeDto;
     }
}
