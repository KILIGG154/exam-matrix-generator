package com.kilig.sba_assignment.controller;

import com.kilig.sba_assignment.dto.request.SubjectDTO;
import com.kilig.sba_assignment.dto.response.ResponseBase;
import com.kilig.sba_assignment.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/subjects")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    @GetMapping("/list")
    public ResponseEntity<ResponseBase> getAllSubjects() {
        ResponseBase response = new ResponseBase();
        response.setCode(200);
        response.setMessage("Subjects retrieved successfully");
        response.setData(subjectService.findAll());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseBase> getSubjectById(@PathVariable int id) {
        var subject = subjectService.findById(id);
        ResponseBase response = new ResponseBase();
        if (subject.isPresent()) {
            response.setCode(200);
            response.setMessage("Subject retrieved successfully");
            response.setData(subject);
            return ResponseEntity.ok(response);
        } else {
            response.setCode(404);
            response.setMessage("Subject not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseBase> deleteSubjectById(@PathVariable int id) {
        subjectService.deleteById(id);
        ResponseBase response = new ResponseBase();
        response.setCode(200);
        response.setMessage("Subject deleted successfully");
        response.setData(null);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseBase> updateSubject(@PathVariable int id, @RequestBody SubjectDTO subjectDTO) {
        var updatedSubject = subjectService.updateSubject(subjectDTO, id);
        ResponseBase response = new ResponseBase();
        if (updatedSubject != null) {
            response.setCode(200);
            response.setMessage("Subject updated successfully");
            response.setData(updatedSubject);
            return ResponseEntity.ok(response);
        } else {
            response.setCode(404);
            response.setMessage("Subject not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }
}
