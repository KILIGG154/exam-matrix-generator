package com.kilig.sba_assignment.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "matrix_question")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class MatrixQuestion {
    @EmbeddedId
    private MatrixQuestionId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("matrixId")
    @JoinColumn(name = "matrix_id")
    @JsonIgnoreProperties({"matrixQuestions", "teacherMatrices", "exams", "hibernateLazyInitializer", "handler"})
    private Matrix matrix;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("questionId")
    @JoinColumn(name = "question_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Question question;

    @Column(name = "question_order")
    private Integer questionOrder;

    @Column(name = "assigned_at")
    private LocalDateTime assignedAt;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public MatrixQuestion(Matrix matrix, Question question, Integer questionOrder) {
        this.matrix = matrix;
        this.question = question;
        this.questionOrder = questionOrder;
        this.id = new MatrixQuestionId(
            matrix != null ? matrix.getMatrixId() : null,
            question != null ? question.getQuestionId() : null
        );
    }
}
