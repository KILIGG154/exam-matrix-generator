package com.kilig.sba_assignment.controller;

import com.kilig.sba_assignment.dto.request.QuesstionRequest;
import com.kilig.sba_assignment.dto.request.QuestionDTO;
import com.kilig.sba_assignment.dto.response.ResponseBase;
import com.kilig.sba_assignment.model.Question;
import com.kilig.sba_assignment.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class QuestionController {
    @Autowired
    private QuestionService questionService;

    @PostMapping("/questions")
    public ResponseEntity<ResponseBase> createQuestion(@RequestBody QuestionDTO questionDTO) {
        // Implementation for creating a question
        Question newQuestion = questionService.addQuestion(questionDTO);
        if (newQuestion != null) {
            ResponseBase response = new ResponseBase();
            response.setCode(201);
            response.setMessage("Question created successfully");
            response.setData(newQuestion);
            return ResponseEntity.status(201).body(response);
        } else {
            ResponseBase response = new ResponseBase();
            response.setCode(409);
            response.setMessage("Failed to create question");
            response.setData(null);
            return ResponseEntity.status(400).body(response);
        }
    }

    @PostMapping("/questions/{questionId}/{levelId}")
    public ResponseEntity<ResponseBase> setQuestionLevel(@PathVariable int questionId, @PathVariable int levelId) {
        // Implementation for setting question level
        Question updatedQuestion = questionService.setQuestionLevel(questionId, levelId);
        if (updatedQuestion != null) {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Question level set successfully");
            response.setData(updatedQuestion);
            return ResponseEntity.ok(response);
        } else {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage("Question not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @PostMapping("/questions/type/{questionTypeId}/{questionId}")
    public ResponseEntity<ResponseBase> setQuestionType(@PathVariable int questionTypeId, @PathVariable int questionId) {
        // Implementation for setting question type
        Question updatedQuestion = questionService.setQuestionType(questionId, questionTypeId);
        if (updatedQuestion != null) {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Question type set successfully");
            response.setData(updatedQuestion);
            return ResponseEntity.ok(response);
        } else {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage("Question not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @PostMapping("/questions/lesson/{questionId}/{lessonId}")
    public ResponseEntity<ResponseBase> setLessonToQuestion(@PathVariable int questionId, @PathVariable int lessonId) {
        // Implementation for setting lesson to question
        Question updatedQuestion = questionService.setLessonToQuestion(questionId, lessonId);
        if (updatedQuestion != null) {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Lesson set to question successfully");
            response.setData(updatedQuestion);
            return ResponseEntity.ok(response);
        } else {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage("Question not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @DeleteMapping("/questions/{questionId}")
    public ResponseEntity<ResponseBase> deleteQuestion(@PathVariable int questionId) {
        questionService.deleteById(questionId);
        ResponseBase response = new ResponseBase();
        response.setCode(200);
        response.setMessage("Question deleted successfully");
        response.setData(null);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/questions/list")
    public ResponseEntity<ResponseBase> getAllQuestions() {
        ResponseBase response = new ResponseBase();
        response.setCode(200);
        response.setMessage("Questions retrieved successfully");
        response.setData(questionService.findAll());
        return ResponseEntity.ok(response);
    }

    @PutMapping("/questions/{questionId}")
    public ResponseEntity<ResponseBase> updateQuestion(@PathVariable int questionId, @RequestBody QuesstionRequest questionDTO) {
        Question updatedQuestion = questionService.save(questionDTO, questionId);
        if (updatedQuestion != null) {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Question updated successfully");
            response.setData(updatedQuestion);
            return ResponseEntity.ok(response);
        } else {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage("Question not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @PostMapping("/questions/{questionId}/option/{optionId}")
    public ResponseEntity<ResponseBase> setOptionToQuestion(@PathVariable int questionId, @PathVariable int optionId) {
        // Implementation for setting option to question
        Question updatedQuestion = questionService.setOptionQuestion(questionId, optionId);
        if (updatedQuestion != null) {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Option set to question successfully");
            response.setData(updatedQuestion);
            return ResponseEntity.ok(response);
        } else {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage("Question not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

}
