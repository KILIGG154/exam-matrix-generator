package com.kilig.sba_assignment.controller;

import com.kilig.sba_assignment.dto.request.OptionDTO;
import com.kilig.sba_assignment.dto.response.ResponseBase;
import com.kilig.sba_assignment.model.Options;
import com.kilig.sba_assignment.service.OptionsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/options")
public class OptionControllerr {

    @Autowired
    private OptionsService optionsService;


    @PostMapping("/")
    public ResponseEntity<ResponseBase> createOptions(@RequestBody OptionDTO options) {
        Options newOptions = optionsService.createOption(options);
        if (newOptions != null) {
            ResponseBase response = new ResponseBase();
            response.setCode(201);
            response.setMessage("Options created successfully");
            response.setData(newOptions);
            return ResponseEntity.status(201).body(response);
        } else {
            ResponseBase response = new ResponseBase();
            response.setCode(400);
            response.setMessage("Failed to create options");
            response.setData(null);
            return ResponseEntity.status(400).body(response);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseBase> getOptionsById(@PathVariable int id) {
        Optional<Options> response = optionsService.findById(id);
        if (response.isPresent()) {
            ResponseBase responseBase = new ResponseBase();
            responseBase.setCode(200);
            responseBase.setMessage("Options retrieved successfully");
            responseBase.setData(response);
            return ResponseEntity.ok(responseBase);
        } else {
            ResponseBase responseBase = new ResponseBase();
            responseBase.setCode(404);
            responseBase.setMessage("Options not found");
            responseBase.setData(null);
            return ResponseEntity.status(404).body(responseBase);
        }
    }

    @GetMapping("/list")
    public ResponseEntity<ResponseBase> getAllOptions() {
        ResponseBase response = new ResponseBase();
        response.setCode(200);
        response.setMessage("Options retrieved successfully");
        response.setData(optionsService.findAll());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseBase> deleteOptionsById(@PathVariable int id) {
        optionsService.deleteById(id);
        ResponseBase response = new ResponseBase();
        response.setCode(200);
        response.setMessage("Options deleted successfully");
        response.setData(null);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}"  )
    public ResponseEntity<ResponseBase> updateOptions(@PathVariable int id, @RequestBody OptionDTO options) {
        Options updatedOptions = optionsService.updateOption(id, options);
        if (updatedOptions != null) {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Options updated successfully");
            response.setData(updatedOptions);
            return ResponseEntity.ok(response);
        } else {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage("Options not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

//    @PostMapping("/{optionId}/question/{questionId}")
//    public ResponseEntity<ResponseBase> setQuestionToOptions(@PathVariable int optionId, @PathVariable int questionId) {
//        Options updatedOptions = optionsService.setOptionToQuestion(optionId, questionId);
//        if (updatedOptions != null) {
//            ResponseBase response = new ResponseBase();
//            response.setCode(200);
//            response.setMessage("Question set to options successfully");
//            response.setData(updatedOptions);
//            return ResponseEntity.ok(response);
//        } else {
//            ResponseBase response = new ResponseBase();
//            response.setCode(404);
//            response.setMessage("Options not found");
//            response.setData(null);
//            return ResponseEntity.status(404).body(response);
//        }
//    }
}
