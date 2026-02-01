package com.kilig.sba_assignment.controller;

import com.kilig.sba_assignment.dto.request.QuestionTypeDTO;
import com.kilig.sba_assignment.dto.response.ResponseBase;
import com.kilig.sba_assignment.service.QuestionTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/question-types")
public class QuestionTypeController {

    @Autowired
    private QuestionTypeService questionTypeService;

    @GetMapping("/list")
    public ResponseEntity<ResponseBase> getAllQuestionTypes() {
        ResponseBase response = new ResponseBase();
        response.setCode(200);
        response.setMessage("Question types retrieved successfully");
        response.setData(questionTypeService.findAll());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseBase> getQuestionTypeById(@PathVariable int id) {
        var questionType = questionTypeService.findById(id);
        ResponseBase response = new ResponseBase();
        if (questionType.isPresent()) {
            response.setCode(200);
            response.setMessage("Question type retrieved successfully");
            response.setData(questionType);
            return ResponseEntity.ok(response);
        } else {
            response.setCode(404);
            response.setMessage("Question type not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseBase> deleteQuestionTypeById(@PathVariable int id) {
        questionTypeService.deleteById(id);
        ResponseBase response = new ResponseBase();
        response.setCode(200);
        response.setMessage("Question type deleted successfully");
        response.setData(null);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseBase> updateQuestionType(@PathVariable int id, @RequestBody QuestionTypeDTO newTypeName) {
        var updatedQuestionType = questionTypeService.updateQuestionType(newTypeName, id);
        if (updatedQuestionType != null) {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Question type updated successfully");
            response.setData(updatedQuestionType);
            return ResponseEntity.ok(response);
        } else {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage("Question type not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }
}
