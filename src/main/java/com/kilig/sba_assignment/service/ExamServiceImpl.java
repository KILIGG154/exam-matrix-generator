package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.dto.request.ExamDTO;
import com.kilig.sba_assignment.exception.DuplicateEntityException;
import com.kilig.sba_assignment.exception.EntityNotFoundException;
import com.kilig.sba_assignment.model.Exam;
import com.kilig.sba_assignment.model.Matrix;
import com.kilig.sba_assignment.model.Question;
import com.kilig.sba_assignment.repository.ExamRepository;
import com.kilig.sba_assignment.repository.MatrixRepository;
import com.kilig.sba_assignment.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ExamServiceImpl implements ExamService {

    @Autowired
    private ExamRepository examRepository;

    @Autowired
    private MatrixRepository matrixRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Override
    public Exam creatExam(ExamDTO exam) {
        Exam newExam = new Exam();
        Exam exitedExam = examRepository.findById(newExam.getExamId()).orElse(null);
        if (exitedExam == null) {
            newExam.setExamTitle(exam.getExamTitle());
            newExam.setExamDescription(exam.getExamDescription());
            newExam.setTotalMarks(exam.getTotalMarks());
            newExam.setPassingMarks(exam.getPassingMarks());
            newExam.setDurationInMinutes(exam.getDurationInMinutes());
            newExam.setExamDate(exam.getExamDate());
            newExam.setCreatedAt(LocalDateTime.now());
            newExam.setUpdatedAt(LocalDateTime.now());
            return examRepository.save(newExam);
        }
        return null;
    }

    @Override
    public List<Question> getQuestionsByExamId(int examId) {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new EntityNotFoundException("Exam not found"));

        // Lấy questions từ matrix của exam
        return questionRepository.findQuestionsByExamId(examId);

    }


    @Override
    public List<Exam> findAll() {
        return examRepository.findAll();
    }

    @Override
    public Optional<Exam> findById(int id) {
        return examRepository.findById(id);
    }

    @Override
    public Exam save(Exam exam) {
        return examRepository.save(exam);
    }

    @Override
    public void deleteById(int id) {
        examRepository.deleteById(id);
    }
}

