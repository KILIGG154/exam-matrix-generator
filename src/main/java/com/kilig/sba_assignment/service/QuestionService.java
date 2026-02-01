package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.dto.request.QuesstionRequest;
import com.kilig.sba_assignment.dto.request.QuestionDTO;
import com.kilig.sba_assignment.model.Question;
import java.util.List;
import java.util.Optional;

public interface QuestionService {
    List<Question> findAll();
    Optional<Question> findById(int id);
    Question save(QuesstionRequest question, int id);
    void deleteById(int id);
    Question addQuestion(QuestionDTO question);
    Question setQuestionLevel(int questionId, int levelId);
    Question setQuestionType(int questionTypeId, int questionId);
    Question setLessonToQuestion(int questionId, int lessonId);
    Question setOptionQuestion(int questionId, int optionId);
    Question createdQuestion(QuestionDTO questionDTO);

}

