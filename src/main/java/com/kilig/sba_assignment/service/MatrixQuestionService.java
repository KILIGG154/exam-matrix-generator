package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.model.MatrixQuestion;
import com.kilig.sba_assignment.model.MatrixQuestionId;
import java.util.List;
import java.util.Optional;

public interface MatrixQuestionService {
    List<MatrixQuestion> findAll();
    Optional<MatrixQuestion> findById(MatrixQuestionId id);
    MatrixQuestion assignQuestionToMatrix(int matrixId, int questionId, int questionOrder);
    List<MatrixQuestion> findByMatrixId(int matrixId);
    List<MatrixQuestion> findByQuestionId(int questionId);
    List<MatrixQuestion> findByMatrixIdOrderByQuestionOrder(int matrixId);
    void deleteById(MatrixQuestionId id);
    void removeQuestionFromMatrix(int matrixId, int questionId);
}
