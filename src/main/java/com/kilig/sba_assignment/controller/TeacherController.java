package com.kilig.sba_assignment.controller;

import com.kilig.sba_assignment.dto.request.TeacherDTO;
import com.kilig.sba_assignment.dto.request.TeacherMatrixDTO;
import com.kilig.sba_assignment.dto.request.TeacherRequest;
import com.kilig.sba_assignment.dto.response.ResponseBase;
import com.kilig.sba_assignment.model.Teacher;
import com.kilig.sba_assignment.model.TeacherMatrix;
import com.kilig.sba_assignment.model.TeacherMatrixId;
import com.kilig.sba_assignment.service.TeacherMatrixService;
import com.kilig.sba_assignment.service.TeacherService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@Tag(name = "Teacher", description = "Teacher management APIs")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    @Autowired
    private TeacherMatrixService teacherMatrixService;

    @Operation(
        summary = "Create a new teacher",
        description = "Create a new teacher account and return JWT token"
    )
    @PostMapping("/v1/teachers")
    public ResponseEntity<ResponseBase> createTeacher(@RequestBody TeacherRequest teacher) {
        try {
            Map<String, Object> result = teacherService.addNewTeacher(teacher);
            ResponseBase response = new ResponseBase();
            response.setCode(201);
            response.setMessage("Teacher created successfully");
            response.setData(result);  // Now includes both teacher and token
            return ResponseEntity.status(201).body(response);
        } catch (RuntimeException e) {
            ResponseBase response = new ResponseBase();
            response.setCode(409);
            response.setMessage(e.getMessage());
            response.setData(null);
            return ResponseEntity.status(409).body(response);
        }
    }

    @Operation(
        summary = "Login for teachers",
        description = "Authenticate teacher and return JWT token"
    )
    @PostMapping("/auth/login")
    public ResponseEntity<ResponseBase> login(@RequestBody TeacherDTO teacher) {
        try {
            Map<String, Object> loginResult = teacherService.login(teacher);
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Login successful");
            response.setData(loginResult);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ResponseBase response = new ResponseBase();
            response.setCode(401);
            response.setMessage("Invalid username or password");
            response.setData(null);
            return ResponseEntity.status(401).body(response);
        }
    }

    @Operation(
        summary = "Get all teachers",
        description = "Get list of all teachers (Admin only)",
        security = { @SecurityRequirement(name = "Bearer Authentication") }
    )
    @GetMapping("/v1/teachers")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseBase> getAllTeachers() {
        try {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Teachers retrieved successfully");
            response.setData(teacherService.findAll());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ResponseBase response = new ResponseBase();
            response.setCode(403);
            response.setMessage("Access denied");
            response.setData(null);
            return ResponseEntity.status(403).body(response);
        }
    }

    @PutMapping("/{teacherId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
    public ResponseEntity<ResponseBase> updateTeacher(@PathVariable int teacherId, @RequestBody TeacherRequest teacherRequest) {
        try {
            Teacher result = teacherService.updateTeacher(teacherRequest, teacherId);
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Teacher updated successfully");
            response.setData(result);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage(e.getMessage());
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @DeleteMapping("/{teacherId}")
    @PreAuthorize("hasRole('ADMIN')" )
    public ResponseEntity<ResponseBase> deleteTeacher(@PathVariable int teacherId) {
        try {
            teacherService.deactivateTeacher(teacherId);
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Teacher deleted successfully");
            response.setData(null);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage(e.getMessage());
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @GetMapping("/{teacherId}")
    public ResponseEntity<ResponseBase> getTeacherById(@PathVariable int teacherId) {
        try {
            Optional<Teacher> teacher = teacherService.findByIdTeacher(teacherId);
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Teacher retrieved successfully");
            response.setData(teacher);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage(e.getMessage());
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<ResponseBase> getTeacherByEmail(@PathVariable String email) {
        try {
            Optional<Teacher> teacher = teacherService.findByTeacherEmail(email);
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Teacher retrieved successfully");
            response.setData(teacher);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage(e.getMessage());
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<ResponseBase> getTeacherByName(@PathVariable String name) {
        try {
            Teacher teacher = teacherService.findByTeacherName(name);
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Teacher retrieved successfully");
            response.setData(teacher);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage(e.getMessage());
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @Operation(
        summary = "Assign teacher to matrix",
        description = "Create a relationship between teacher and matrix (Admin only)",
        security = { @SecurityRequirement(name = "Bearer Authentication") }
    )
    @PostMapping("/v1/teachers/{teacherId}/matrices/{matrixId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
    public ResponseEntity<ResponseBase> assignTeacherToMatrix(
            @PathVariable int teacherId,
            @PathVariable int matrixId) {
        try {
            TeacherMatrix result = teacherMatrixService.assignTeacherToMatrix(teacherId, matrixId);
            ResponseBase response = new ResponseBase();
            response.setCode(201);
            response.setMessage("Teacher assigned to matrix successfully");
            response.setData(result);
            return ResponseEntity.status(201).body(response);
        } catch (Exception e) {
            ResponseBase response = new ResponseBase();
            response.setCode(400);
            response.setMessage(e.getMessage());
            response.setData(null);
            return ResponseEntity.status(400).body(response);
        }
    }

    @Operation(
        summary = "Get all teacher-matrix assignments",
        description = "Get all teacher-matrix relationships (Admin only)",
        security = { @SecurityRequirement(name = "Bearer Authentication") }
    )
    @GetMapping("/v1/teacher-matrices")
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
    public ResponseEntity<ResponseBase> getAllTeacherMatrices() {
        try {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Teacher-Matrix assignments retrieved successfully");
            response.setData(teacherMatrixService.findAll());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ResponseBase response = new ResponseBase();
            response.setCode(500);
            response.setMessage("Error retrieving teacher-matrix assignments");
            response.setData(null);
            return ResponseEntity.status(500).body(response);
        }
    }

    @Operation(
        summary = "Get matrices by teacher",
        description = "Get all matrices assigned to a specific teacher",
        security = { @SecurityRequirement(name = "Bearer Authentication") }
    )
    @GetMapping("/v1/teachers/{teacherId}/matrices")
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
    public ResponseEntity<ResponseBase> getMatricesByTeacher(@PathVariable int teacherId) {
        try {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Matrices for teacher retrieved successfully");
            response.setData(teacherMatrixService.findByTeacherId(teacherId));
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage(e.getMessage());
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @Operation(
        summary = "Get teachers by matrix",
        description = "Get all teachers assigned to a specific matrix",
        security = { @SecurityRequirement(name = "Bearer Authentication") }
    )
    @GetMapping("/v1/matrices/{matrixId}/teachers")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseBase> getTeachersByMatrix(@PathVariable int matrixId) {
        try {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Teachers for matrix retrieved successfully");
            response.setData(teacherMatrixService.findByMatrixId(matrixId));
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage(e.getMessage());
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @Operation(
        summary = "Remove teacher from matrix",
        description = "Delete the relationship between teacher and matrix (Admin only)",
        security = { @SecurityRequirement(name = "Bearer Authentication") }
    )
    @DeleteMapping("/v1/teachers/{teacherId}/matrices/{matrixId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
    public ResponseEntity<ResponseBase> removeTeacherFromMatrix(
            @PathVariable int teacherId,
            @PathVariable int matrixId) {
        try {
            teacherMatrixService.removeTeacherFromMatrix(teacherId, matrixId);
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Teacher removed from matrix successfully");
            response.setData(null);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage(e.getMessage());
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @Operation(
        summary = "Delete teacher-matrix assignment by ID",
        description = "Delete a specific teacher-matrix assignment (Admin only)",
        security = { @SecurityRequirement(name = "Bearer Authentication") }
    )
    @DeleteMapping("/v1/teacher-matrices/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseBase> deleteTeacherMatrix(@PathVariable TeacherMatrixId id) {
        try {
            teacherMatrixService.deleteById(id);
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Teacher-Matrix assignment deleted successfully");
            response.setData(null);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage(e.getMessage());
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }
}
