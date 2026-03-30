package com.example.fluxo_ages_2.professores.service;

import com.example.fluxo_ages_2.professores.dto.GradeDTO;
import com.example.fluxo_ages_2.professores.entity.GradeEntity;
import com.example.fluxo_ages_2.professores.entity.StudentEntity;
import com.example.fluxo_ages_2.professores.mapper.GradeMapper;
import com.example.fluxo_ages_2.professores.repository.GradeRepository;
import com.example.fluxo_ages_2.professores.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class GradeService {

    private GradeEntity gradeEntity;
    private GradeMapper gradeMapper;
    private GradeRepository gradeRepository;
    private StudentRepository studentRepository;

    private GradeDTO createGrade(GradeDTO gradeDto) {
        StudentEntity student = studentRepository.findById(gradeDto.getStudent().getId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        GradeEntity gradeEntity = gradeMapper.fromGradeDTOToGradeEntity(gradeDto);
        gradeEntity.setStudent(student);

        gradeEntity = gradeRepository.save(gradeEntity);

        return gradeMapper.fromGradeEntityToGradeDTO(gradeEntity);
    }
}
