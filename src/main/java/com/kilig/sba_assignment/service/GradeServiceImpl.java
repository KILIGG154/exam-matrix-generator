package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.dto.request.GradeDTO;
import com.kilig.sba_assignment.model.Grade;
import com.kilig.sba_assignment.repository.GradeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class GradeServiceImpl implements GradeService {

    @Autowired
    private GradeRepository gradeRepository;


    @Override
    public List<Grade> findAll() {
        return gradeRepository.findAll();
    }



    @Override
    public Optional<Grade> findById(int id) {
        return gradeRepository.findById(id);
    }

    @Override
    public Grade save(Grade grade) {
        return gradeRepository.save(grade);
    }

    @Override
    public Grade updateById(int id, GradeDTO gradeDTO) {
        Optional<Grade> existingGrade = gradeRepository.findById(id);
        if (existingGrade.isPresent()) {
            Grade gradeToUpdate = existingGrade.get();
            gradeToUpdate.setGradeName(gradeDTO.getGradeName());
            gradeToUpdate.setGradeDescription(gradeDTO.getGradeDescription());
            gradeToUpdate.setGradeLevel(gradeDTO.getGradeLevel());
            gradeToUpdate.setUpdatedAt(LocalDateTime.now());
            return gradeRepository.save(gradeToUpdate);
        }
        return null;
    }

    @Override
    public Grade creatGrade(GradeDTO gradeDTO) {
        return null;
    }

    @Override
    public void deleteById(int id) {
        gradeRepository.deleteById(id);
    }
}

