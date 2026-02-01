package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.dto.request.MatrixDTO;
import com.kilig.sba_assignment.exception.EntityNotFoundException;
import com.kilig.sba_assignment.model.Exam;
import com.kilig.sba_assignment.model.Matrix;
import com.kilig.sba_assignment.repository.ExamRepository;
import com.kilig.sba_assignment.repository.MatrixRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class MatrixServiceImpl implements MatrixService {
    private final MatrixRepository matrixRepository;

    @Autowired
    private ExamRepository examRepository;

    @Autowired
    public MatrixServiceImpl(MatrixRepository matrixRepository) {
        this.matrixRepository = matrixRepository;
    }

    @Override
    public List<Matrix> findAll() {
        return matrixRepository.findAll();
    }

    @Override
    public Optional<Matrix> findById(int id) {
        return matrixRepository.findByMatrixId(id);
    }

    @Override
    public Matrix save(Matrix matrix) {
        return matrixRepository.save(matrix);
    }

    @Override
    public Matrix setExamToMatrix(int matrixId, int examId) {
        Matrix matrix = matrixRepository.findById(matrixId)
                .orElseThrow(() -> new EntityNotFoundException("Matrix not found with id: " + matrixId));
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new EntityNotFoundException("Exam not found with id: " + examId));

        // Set matrix to exam (this is the correct way in JPA with ManyToOne relationship)
        exam.setMatrix(matrix);
        exam.setUpdatedAt(LocalDateTime.now());
        examRepository.save(exam);

        // Update matrix's updated time
        matrix.setUpdatedAt(LocalDateTime.now());
        return matrixRepository.save(matrix);
    }

    @Override
    public void deleteById(int id) {
        matrixRepository.deleteById(id);
    }

    @Override
    public Matrix addNewMatrix(MatrixDTO matrix) {
        Matrix newMatrix = new Matrix();
        if (newMatrix.getMatrixName() == null) {
            newMatrix.setMatrixName(matrix.getMatrixName());
            newMatrix.setMatrixDescription(matrix.getMatrixDescription());
            newMatrix.setTotalQuestions(matrix.getTotalQuestions());
            newMatrix.setCreatedAt(LocalDateTime.now());
            newMatrix.setUpdatedAt(LocalDateTime.now());
            return matrixRepository.save(newMatrix);
        }
        return null;
    }

    @Override
    public Matrix updateMatrix(MatrixDTO matrix, int id) {
        Matrix existingMatrix = matrixRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Matrix not found"));
        existingMatrix.setMatrixName(matrix.getMatrixName());
        existingMatrix.setMatrixDescription(matrix.getMatrixDescription());
        existingMatrix.setUpdatedAt(LocalDateTime.now());
        return matrixRepository.save(existingMatrix);
    }

}
