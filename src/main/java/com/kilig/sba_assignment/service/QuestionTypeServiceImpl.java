package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.dto.request.QuestionTypeDTO;
import com.kilig.sba_assignment.model.QuestionType;
import com.kilig.sba_assignment.repository.QuestionTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuestionTypeServiceImpl implements QuestionTypeService {
    private final QuestionTypeRepository questionTypeRepository;

    @Autowired
    public QuestionTypeServiceImpl(QuestionTypeRepository questionTypeRepository) {
        this.questionTypeRepository = questionTypeRepository;
    }

    @Override
    public List<QuestionType> findAll() {
        return questionTypeRepository.findAll();
    }

    @Override
    public Optional<QuestionType> findById(int id) {
        return questionTypeRepository.findById(id);
    }

    @Override
    public QuestionType save(QuestionType questionType) {
        return questionTypeRepository.save(questionType);
    }

    @Override
    public void deleteById(int id) {
        questionTypeRepository.deleteById(id);
    }

    @Override
    public QuestionType updateQuestionType(QuestionTypeDTO questionType, int id) {
        Optional<QuestionType> existingQuestionType = questionTypeRepository.findById(id);
        if (existingQuestionType.isPresent()) {
            QuestionType questionTypeToUpdate = existingQuestionType.get();
            questionTypeToUpdate.setTypeName(questionType.getTypeName());
            return questionTypeRepository.save(questionTypeToUpdate);
        }
        return null;
    }
}

