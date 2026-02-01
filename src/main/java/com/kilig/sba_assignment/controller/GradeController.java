package com.kilig.sba_assignment.controller;

import com.kilig.sba_assignment.dto.request.GradeDTO;
import com.kilig.sba_assignment.dto.response.ResponseBase;
import com.kilig.sba_assignment.model.Grade;
import com.kilig.sba_assignment.service.GradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/grades")
public class GradeController {

    @Autowired
    private GradeService gradeService;

    @GetMapping("/list")
    public ResponseEntity<ResponseBase> getAllGrades() {
        ResponseBase response = new ResponseBase();
        response.setCode(200);
        response.setMessage("Grades retrieved successfully");
        response.setData(gradeService.findAll());
        return ResponseEntity.ok(response);
    }

    @GetMapping("{id}")
    public ResponseEntity<ResponseBase> getGradeById( @PathVariable int id) {
        Optional<Grade> grade = gradeService.findById(id);
        if (grade.isPresent()) {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Grade retrieved successfully");
            response.setData(grade);
            return ResponseEntity.ok(response);
        } else {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage("Grade not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ResponseBase> deleteGradeById (@PathVariable int id) {
        gradeService.deleteById(id);
        ResponseBase response = new ResponseBase();
        response.setCode(200);
        response.setMessage("Grade deleted successfully");
        response.setData(null);
        return ResponseEntity.ok(response);
    }

    @PutMapping("{id}")
    public ResponseEntity<ResponseBase> updateGrade(@PathVariable int id, @RequestBody GradeDTO gradeDTO) {
        Grade updatedGrade = gradeService.updateById(id ,gradeDTO);
        ResponseBase response = new ResponseBase();
        if (updatedGrade != null) {
            response.setCode(200);
            response.setMessage("Grade updated successfully");
            response.setData(updatedGrade);
            return ResponseEntity.ok(response);
        } else {
            response.setCode(404);
            response.setMessage("Grade not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }
}
