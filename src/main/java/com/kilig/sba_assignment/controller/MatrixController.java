package com.kilig.sba_assignment.controller;

import com.kilig.sba_assignment.dto.request.MatrixDTO;
import com.kilig.sba_assignment.dto.response.ResponseBase;
import com.kilig.sba_assignment.model.Matrix;
import com.kilig.sba_assignment.model.MatrixQuestion;
import com.kilig.sba_assignment.model.MatrixQuestionId;
import com.kilig.sba_assignment.model.TeacherMatrix;
import com.kilig.sba_assignment.service.MatrixQuestionService;
import com.kilig.sba_assignment.service.MatrixService;
import com.kilig.sba_assignment.service.TeacherMatrixService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/matrix")
@Tag(name = "Matrix", description = "Matrix management APIs")
public class MatrixController {

    @Autowired
    private MatrixService matrixService;

    @Autowired
    private TeacherMatrixService teacherMatrixService;

    @Autowired
    private MatrixQuestionService matrixQuestionService;

    @PostMapping("/new")
    public ResponseEntity<ResponseBase> createMatrix(@RequestBody MatrixDTO matrixDTO) {
        Matrix newMatrix = matrixService.addNewMatrix(matrixDTO);
        if (newMatrix != null) {
            ResponseBase response = new ResponseBase();
            response.setCode(201);
            response.setMessage("Matrix created successfully");
            response.setData(newMatrix);
            return ResponseEntity.status(201).body(response);
        } else {
            ResponseBase response = new ResponseBase();
            response.setCode(409);
            response.setMessage("Failed to create matrix");
            response.setData(null);
            return ResponseEntity.status(400).body(response);
        }
    }

    @PostMapping("{teacherId}/{matrixId}")
    public ResponseEntity<ResponseBase> assignMatrixToTeacher(@PathVariable int teacherId, @PathVariable int matrixId) {
        TeacherMatrix assignedMatrix = teacherMatrixService.assignTeacherToMatrix(teacherId, matrixId);
        if (assignedMatrix != null) {
            ResponseBase response = new ResponseBase();
            response.setCode(201);
            response.setMessage("Matrix assigned to teacher successfully");
            response.setData(assignedMatrix);
            return ResponseEntity.status(201).body(response);
        } else {
            ResponseBase response = new ResponseBase();
            response.setCode(409);
            response.setMessage("Failed to assign matrix to teacher");
            response.setData(null);
            return ResponseEntity.status(400).body(response);
        }
    }

    @GetMapping("/list")
    public ResponseEntity<ResponseBase> getAllMatrices() {
        ResponseBase response = new ResponseBase();
        response.setCode(200);
        response.setMessage("Matrices retrieved successfully");
        response.setData(matrixService.findAll());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{matrixId}")
    public ResponseEntity<ResponseBase> getMatrixById(@PathVariable int matrixId) {
        Optional<Matrix> matrix = matrixService.findById(matrixId);
        if (matrix.isPresent()) {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Matrix retrieved successfully");
            response.setData(matrix);
            return ResponseEntity.ok(response);
        } else {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage("Matrix not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @PutMapping("/{matrixId}")
    public ResponseEntity<ResponseBase> updateMatrix(@PathVariable int matrixId, @RequestBody MatrixDTO matrixDTO) {
        Matrix updatedMatrix = matrixService.updateMatrix(matrixDTO, matrixId);
        if (updatedMatrix != null) {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Matrix updated successfully");
            response.setData(updatedMatrix);
            return ResponseEntity.ok(response);
        } else {
            ResponseBase response = new ResponseBase();
            response.setCode(404);
            response.setMessage("Matrix not found");
            response.setData(null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @DeleteMapping("/{matrixId}")
    public ResponseEntity<ResponseBase> deleteMatrix(@PathVariable int matrixId) {
        matrixService.deleteById(matrixId);
        ResponseBase response = new ResponseBase();
        response.setCode(200);
        response.setMessage("Matrix deleted successfully");
        response.setData(null);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{matrixID}/exam/{examID}")
    public ResponseEntity<ResponseBase> assignMatrixToExam(@PathVariable int matrixID, @PathVariable int examID) {
        Matrix assignedMatrix = matrixService.setExamToMatrix(matrixID, examID);
        if (assignedMatrix != null) {
            ResponseBase response = new ResponseBase();
            response.setCode(201);
            response.setMessage("Matrix assigned to exam successfully");
            response.setData(assignedMatrix);
            return ResponseEntity.status(201).body(response);
        } else {
            ResponseBase response = new ResponseBase();
            response.setCode(409);
            response.setMessage("Failed to assign matrix to exam");
            response.setData(null);
            return ResponseEntity.status(400).body(response);
        }
    }

    @Operation(
        summary = "Assign question to matrix",
        description = "Create a relationship between matrix and question (Admin or Teacher)",
        security = { @SecurityRequirement(name = "Bearer Authentication") }
    )
    @PostMapping("/v1/matrices/{matrixId}/questions/{questionId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
    public ResponseEntity<ResponseBase> assignQuestionToMatrix(
            @PathVariable int matrixId,
            @PathVariable int questionId,
            @RequestParam(defaultValue = "0") int questionOrder) {
        try {
            MatrixQuestion result = matrixQuestionService.assignQuestionToMatrix(matrixId, questionId, questionOrder);
            ResponseBase response = new ResponseBase();
            response.setCode(201);
            response.setMessage("Question assigned to matrix successfully");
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
        summary = "Get all matrix-question assignments",
        description = "Get all matrix-question relationships (Admin or Teacher)",
        security = { @SecurityRequirement(name = "Bearer Authentication") }
    )
    @GetMapping("/v1/matrix-questions")
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
    public ResponseEntity<ResponseBase> getAllMatrixQuestions() {
        try {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Matrix-Question assignments retrieved successfully");
            response.setData(matrixQuestionService.findAll());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ResponseBase response = new ResponseBase();
            response.setCode(500);
            response.setMessage("Error retrieving matrix-question assignments");
            response.setData(null);
            return ResponseEntity.status(500).body(response);
        }
    }

    @Operation(
        summary = "Get questions by matrix",
        description = "Get all questions assigned to a specific matrix",
        security = { @SecurityRequirement(name = "Bearer Authentication") }
    )
    @GetMapping("/v1/matrices/{matrixId}/questions")
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
    public ResponseEntity<ResponseBase> getQuestionsByMatrix(@PathVariable int matrixId) {
        try {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Questions for matrix retrieved successfully");
            response.setData(matrixQuestionService.findByMatrixId(matrixId));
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
        summary = "Get questions by matrix (ordered)",
        description = "Get all questions assigned to a specific matrix ordered by question order",
        security = { @SecurityRequirement(name = "Bearer Authentication") }
    )
    @GetMapping("/v1/matrices/{matrixId}/questions/ordered")
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
    public ResponseEntity<ResponseBase> getQuestionsByMatrixOrdered(@PathVariable int matrixId) {
        try {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Ordered questions for matrix retrieved successfully");
            response.setData(matrixQuestionService.findByMatrixIdOrderByQuestionOrder(matrixId));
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
        summary = "Get matrices by question",
        description = "Get all matrices that contain a specific question",
        security = { @SecurityRequirement(name = "Bearer Authentication") }
    )
    @GetMapping("/v1/questions/{questionId}/matrices")
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
    public ResponseEntity<ResponseBase> getMatricesByQuestion(@PathVariable int questionId) {
        try {
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Matrices for question retrieved successfully");
            response.setData(matrixQuestionService.findByQuestionId(questionId));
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
        summary = "Remove question from matrix",
        description = "Delete the relationship between matrix and question (Admin or Teacher)",
        security = { @SecurityRequirement(name = "Bearer Authentication") }
    )
    @DeleteMapping("/v1/matrices/{matrixId}/questions/{questionId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
    public ResponseEntity<ResponseBase> removeQuestionFromMatrix(
            @PathVariable int matrixId,
            @PathVariable int questionId) {
        try {
            matrixQuestionService.removeQuestionFromMatrix(matrixId, questionId);
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Question removed from matrix successfully");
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
        summary = "Delete matrix-question assignment by ID",
        description = "Delete a specific matrix-question assignment (Admin only)",
        security = { @SecurityRequirement(name = "Bearer Authentication") }
    )
    @DeleteMapping("/v1/matrix-questions/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseBase> deleteMatrixQuestion(@PathVariable MatrixQuestionId id) {
        try {
            matrixQuestionService.deleteById(id);
            ResponseBase response = new ResponseBase();
            response.setCode(200);
            response.setMessage("Matrix-Question assignment deleted successfully");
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
