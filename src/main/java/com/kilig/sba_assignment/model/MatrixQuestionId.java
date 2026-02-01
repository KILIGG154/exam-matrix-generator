package com.kilig.sba_assignment.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class MatrixQuestionId implements Serializable {
    @Column(name = "matrix_id")
    private Integer matrixId;

    @Column(name = "question_id")
    private Integer questionId;

    public MatrixQuestionId() {
    }

    public MatrixQuestionId(Integer matrixId, Integer questionId) {
        this.matrixId = matrixId;
        this.questionId = questionId;
    }

    public Integer getQuestionId() {
        return questionId;
    }

    public void setQuestionId(Integer questionId) {
        this.questionId = questionId;
    }

    public Integer getMatrixId() {
        return matrixId;
    }

    public void setMatrixId(Integer matrixId) {
        this.matrixId = matrixId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MatrixQuestionId)) return false;
        MatrixQuestionId that = (MatrixQuestionId) o;
        return Objects.equals(matrixId, that.matrixId) &&
               Objects.equals(questionId, that.questionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(matrixId, questionId);
    }
}
