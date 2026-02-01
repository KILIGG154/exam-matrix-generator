package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.dto.request.ExamDTO;
import com.kilig.sba_assignment.model.Exam;
import com.kilig.sba_assignment.model.Question;

import java.util.List;
import java.util.Optional;

public interface ExamService {
    List<Exam> findAll();
    Optional<Exam> findById(int id);
    Exam save(Exam exam);
    void deleteById(int id);
    Exam creatExam(ExamDTO exam);
    List<Question> getQuestionsByExamId(int examId);
}

