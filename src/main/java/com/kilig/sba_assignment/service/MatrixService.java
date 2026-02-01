package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.dto.request.MatrixDTO;
import com.kilig.sba_assignment.model.Matrix;
import java.util.List;
import java.util.Optional;

public interface MatrixService {
    List<Matrix> findAll();
    Optional<Matrix> findById(int id);
    Matrix save(Matrix matrix);
    void deleteById(int id);
    Matrix addNewMatrix(MatrixDTO matrix);
    Matrix updateMatrix(MatrixDTO matrix, int id);
    Matrix setExamToMatrix(int matrixId, int examId);
}

