package com.kilig.sba_assignment.controller;

import com.kilig.sba_assignment.dto.request.LessonDTO;
import com.kilig.sba_assignment.dto.response.ResponseBase;
import com.kilig.sba_assignment.model.Lesson;
import com.kilig.sba_assignment.service.LessonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/lessons")
public class LessonController {

    @Autowired
    private LessonService lessonService;


    @GetMapping("/{lessonId}/{gradeId}")
    public ResponseEntity<ResponseBase> getLesson(@PathVariable int lessonId, @PathVariable int gradeId) {
        Lesson lesson = lessonService.setLessonToGrade(lessonId, gradeId);
        if (lesson != null) {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Lesson retrieved successfully");
            response.setData(lesson);
            return ResponseEntity.ok(response);
        } else {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage("Lesson not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @GetMapping("/list")
    public ResponseEntity<ResponseBase> getAllLessons() {
        ResponseBase response = new ResponseBase();
        response.setCode(200);
        response.setMessage("Lessons retrieved successfully");
        response.setData(lessonService.findAll());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseBase> deleteLesson(@PathVariable int id) {
        lessonService.deleteById(id);
        ResponseBase response = new ResponseBase();
        response.setCode(200);
        response.setMessage("Lesson deleted successfully");
        response.setData(null);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseBase> updateLesson(@PathVariable int id, @RequestBody LessonDTO lessonDTO) {
        Lesson updatedLesson = lessonService.updateLesson(lessonDTO, id);
        if (updatedLesson != null) {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Lesson updated successfully");
            response.setData(updatedLesson);
            return ResponseEntity.ok(response);
        } else {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage("Lesson not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseBase> getLessonById(@PathVariable int id) {
        Optional<Lesson> lesson = lessonService.findById(id);
        if (lesson.isPresent()) {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Lesson retrieved successfully");
            response.setData(lesson);
            return ResponseEntity.ok(response);
        } else {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage("Lesson not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }





}
