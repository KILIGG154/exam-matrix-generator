package com.kilig.sba_assignment.repository;

import com.kilig.sba_assignment.model.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Integer> {
    Grade findByGradeId(Integer gradeId);
}
