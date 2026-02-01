package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.dto.request.QuestionTypeDTO;
import com.kilig.sba_assignment.model.QuestionType;
import java.util.List;
import java.util.Optional;

public interface QuestionTypeService {
    List<QuestionType> findAll();
    Optional<QuestionType> findById(int id);
    QuestionType save(QuestionType questionType);
    void deleteById(int id);
    QuestionType updateQuestionType(QuestionTypeDTO questionType, int id);
}

