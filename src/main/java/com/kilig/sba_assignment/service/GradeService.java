package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.dto.request.GradeDTO;
import com.kilig.sba_assignment.model.Grade;
import java.util.List;
import java.util.Optional;

public interface GradeService {
    List<Grade> findAll();
    Optional<Grade> findById(int id);
    Grade save(Grade grade);
    void deleteById(int id);
    Grade updateById(int id, GradeDTO gradeDTO);
    Grade creatGrade(GradeDTO gradeDTO);
}

