package com.kilig.sba_assignment.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "teacher_matrix")
public class TeacherMatrix {
    @EmbeddedId
    private TeacherMatrixId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("teacherId")
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("matrixId")
    @JoinColumn(name = "matrix_id")
    private Matrix matrix;

    @Column(name = "assigned_at")
    private LocalDateTime assignedAt;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public TeacherMatrix(Teacher teacher, Matrix matrix) {
        this.teacher = teacher;
        this.matrix = matrix;
        this.id = new TeacherMatrixId(
            teacher != null ? teacher.getTeacherId() : null,
            matrix != null ? matrix.getMatrixId() : null
        );
    }
}
