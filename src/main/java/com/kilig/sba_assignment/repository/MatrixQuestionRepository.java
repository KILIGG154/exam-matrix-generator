package com.kilig.sba_assignment.repository;

import com.kilig.sba_assignment.model.MatrixQuestion;
import com.kilig.sba_assignment.model.MatrixQuestionId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MatrixQuestionRepository extends JpaRepository<MatrixQuestion, MatrixQuestionId> {
    Optional<MatrixQuestion> findByIdMatrixIdAndIdQuestionId(Integer matrixId, Integer questionId);
    List<MatrixQuestion> findByIdMatrixId(Integer matrixId);
    List<MatrixQuestion> findByIdQuestionId(Integer questionId);
    void deleteByIdMatrixIdAndIdQuestionId(Integer matrixId, Integer questionId);
    List<MatrixQuestion> findByIdMatrixIdOrderByQuestionOrderAsc(Integer matrixId);
}
