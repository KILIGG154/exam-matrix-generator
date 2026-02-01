package com.kilig.sba_assignment.controller;

import com.kilig.sba_assignment.dto.request.LevelDTO;
import com.kilig.sba_assignment.dto.response.ResponseBase;
import com.kilig.sba_assignment.model.Level;
import com.kilig.sba_assignment.service.LevelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/levels")
public class LevelController {
    @Autowired
    private LevelService levelService;

    @GetMapping("/list")
    public ResponseEntity<ResponseBase> getAllLevels() {
        ResponseBase response = new ResponseBase();
        response.setCode(200);
        response.setMessage("Levels retrieved successfully");
        response.setData(levelService.findAll());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseBase> getLevelById(@PathVariable int id) {
        Optional<Level> level = levelService.findById(id);
        ResponseBase response = new ResponseBase();
        if (level.isPresent()) {
            response.setCode(200);
            response.setMessage("Level retrieved successfully");
            response.setData(level);
            return ResponseEntity.ok(response);
        } else {
            response.setCode(404);
            response.setMessage("Level not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseBase> deleteLevelById(@PathVariable int id) {
        levelService.deleteById(id);
        ResponseBase response = new ResponseBase();
        response.setCode(200);
        response.setMessage("Level deleted successfully");
        response.setData(null);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseBase> updateLevel(@PathVariable int id, @RequestBody LevelDTO levelDTO) {
        Level updatedLevel = levelService.updateLevel(levelDTO,id);
        ResponseBase response = new ResponseBase();
        if (updatedLevel != null) {
            response.setCode(200);
            response.setMessage("Level updated successfully");
            response.setData(updatedLevel);
            return ResponseEntity.ok(response);
        } else {
            response.setCode(404);
            response.setMessage("Level not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }
}
