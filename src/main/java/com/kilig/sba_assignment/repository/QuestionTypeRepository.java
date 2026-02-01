package com.kilig.sba_assignment.repository;

import com.kilig.sba_assignment.model.QuestionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface QuestionTypeRepository extends JpaRepository<QuestionType, Integer> {
    Optional<QuestionType> findQuestionTypeByQuestionTypeId(Integer questionTypeId);
}
