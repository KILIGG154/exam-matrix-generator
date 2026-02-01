package com.kilig.sba_assignment.controller;

import com.kilig.sba_assignment.dto.request.ExamDTO;
import com.kilig.sba_assignment.dto.response.ResponseBase;
import com.kilig.sba_assignment.model.Question;
import com.kilig.sba_assignment.service.ExamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ExamController {

    @Autowired
    private ExamService examService;

    @PostMapping("/exams")
    public ResponseEntity<ResponseBase> createExam(@RequestBody ExamDTO examDTO) {
        var newExam = examService.creatExam(examDTO);
        ResponseBase response = new ResponseBase();
        if (newExam != null) {
            response.setCode(201);
            response.setMessage("Exam created successfully");
            response.setData(newExam);
            return ResponseEntity.status(201).body(response);
        } else {
            response.setCode(400);
            response.setMessage("Failed to create exam");
            response.setData(null);
            return ResponseEntity.status(400).body(response);
        }
    }

    @GetMapping("/exams")
    public ResponseEntity<ResponseBase> getAllExams() {
        ResponseBase response = new ResponseBase();
        response.setCode(200);
        response.setMessage("Exams retrieved successfully");
        response.setData(examService.findAll());
        return ResponseEntity.ok(response);
    }


    @GetMapping("/{examId}/questions")
    public ResponseEntity<ResponseBase> getQuestionsByExam(@PathVariable int examId) {
        List<Question> questions = examService.getQuestionsByExamId(examId);
        return ResponseEntity.ok(new ResponseBase(200,
                "Questions retrieved successfully", questions));
    }
}
