package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.dto.request.QuesstionRequest;
import com.kilig.sba_assignment.dto.request.QuestionDTO;
import com.kilig.sba_assignment.exception.EntityNotFoundException;
import com.kilig.sba_assignment.model.*;
import com.kilig.sba_assignment.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuestionServiceImpl implements QuestionService {
    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private LevelRepository levelRepository;

    @Autowired
    private QuestionTypeRepository questionTypeRepository;

    @Autowired
    private LessonRepository lessonService;

    @Autowired
    private OptionsRepository optionsRepository;


    @Autowired
    public QuestionServiceImpl(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    @Override
    public List<Question> findAll() {
        return questionRepository.findAll();
    }

    @Override
    public Optional<Question> findById(int id) {
        return questionRepository.findById(id);
    }

    @Override
    public Question createdQuestion(QuestionDTO questionDTO) {
        Question newQuestion = new Question();
        Optional<Question> exitedQuestion = questionRepository.findById(newQuestion.getQuestionId());
        if (exitedQuestion.isPresent()) {
            newQuestion.setQuestionCode(questionDTO.getQuestionCode());
            newQuestion.setQuestionText(questionDTO.getQuestionText());
            newQuestion.setCorrectAnswer(questionDTO.getCorrectAnswer());
            newQuestion.setMark(questionDTO.getMark());
            newQuestion.setExplanation(questionDTO.getExplanation());
            newQuestion.setCreatedAt(LocalDateTime.now());
            newQuestion.setUpdatedAt(LocalDateTime.now());
            return questionRepository.save(newQuestion);
        }
        return null;
    }

    @Override
    public Question save(QuesstionRequest question, int id) {
        Question existingQuestion = questionRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Question not found"));
        existingQuestion.setQuestionCode(question.getQuestionCode());
        existingQuestion.setQuestionText(question.getQuestionText());
        existingQuestion.setCorrectAnswer(question.getCorrectAnswer());
        existingQuestion.setMark(question.getMark());
        existingQuestion.setExplanation(question.getExplanation());
        existingQuestion.setUpdatedAt(LocalDateTime.now());
        return questionRepository.save(existingQuestion);

    }

    @Override
    public void deleteById(int id) {
        questionRepository.deleteById(id);
    }

    @Override
    public Question addQuestion(QuestionDTO question) {
        Question newQuestion = new Question();
        Optional<Question> exitedQuestion = questionRepository.findByQuestionCode(newQuestion.getQuestionCode());
        if (exitedQuestion.isEmpty()) {
            newQuestion.setQuestionCode(question.getQuestionCode());
            newQuestion.setQuestionText(question.getQuestionText());
            newQuestion.setCorrectAnswer(question.getCorrectAnswer());
            newQuestion.setMark(question.getMark());
            newQuestion.setExplanation(question.getExplanation());
            newQuestion.setCreatedAt(LocalDateTime.now());
            newQuestion.setUpdatedAt(LocalDateTime.now());
            return questionRepository.save(newQuestion);
        }
        return null;
    }

    @Override
    public Question setQuestionLevel(int questionId, int levelId) {

       Optional<Level> exitedLevel = levelRepository.findLevelByLevelId(levelId);
        System.out.println("LevelID: " + exitedLevel);
        Question exitedQuestion = questionRepository.findByQuestionId(questionId);
        System.out.println("QuestionId: " + exitedQuestion);
        if (exitedLevel.isPresent() && exitedQuestion != null) {
            exitedQuestion.setLevel(exitedLevel.get());
            return questionRepository.save(exitedQuestion);
        }
        return null;
    }

    @Override
    public Question setQuestionType(int questionId2,int questionTypeId) {
        Question exitedQuestion1 = questionRepository.findByQuestionId(questionId2);
        System.out.println("QuestionId: " + exitedQuestion1);
        Optional<QuestionType> exitedQuestionType = questionTypeRepository.findById(questionTypeId);
        System.out.println("QuestionTypeID: " + exitedQuestionType);
        if (exitedQuestion1 != null && exitedQuestionType.isPresent()) {
            exitedQuestion1.setQuestionType(exitedQuestionType.get());
            return questionRepository.save(exitedQuestion1);
        }
        return null;
    }

    @Override
    public Question setLessonToQuestion(int questionId, int lessonId) {
        Question exitedQuestion = questionRepository.findByQuestionId(questionId);
        Optional<Lesson> exitedLesson = lessonService.findByLessonId(lessonId);
        if (exitedQuestion != null && exitedLesson.isPresent()) {
            exitedQuestion.setLesson(exitedLesson.get());
            return questionRepository.save(exitedQuestion);
        }
        return null;
    }

    @Override
    public Question setOptionQuestion(int questionId, int optionId) {
        Question exitedQuestion = questionRepository.findByQuestionId(questionId);
        Optional<Options> exitedOptionOpt = optionsRepository.findByOptionId(optionId);

        if (exitedQuestion != null && exitedOptionOpt.isPresent()) {
            Options exitedOption = exitedOptionOpt.get();

            // Set question to option (quan hệ ManyToOne - quan trọng!)
            exitedOption.setQuestion(exitedQuestion);
            optionsRepository.save(exitedOption);

            // Update question's updated time
            exitedQuestion.setUpdatedAt(LocalDateTime.now());
            return questionRepository.save(exitedQuestion);
        }
        return null;
    }


}
