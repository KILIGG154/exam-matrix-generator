package com.kilig.sba_assignment.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class TeacherMatrixId implements Serializable {
    @Column(name = "teacher_id")
    private Integer teacherId;

    @Column(name = "matrix_id")
    private Integer matrixId;

    public TeacherMatrixId() {
    }

    public TeacherMatrixId(Integer teacherId, Integer matrixId) {
        this.teacherId = teacherId;
        this.matrixId = matrixId;
    }

    public Integer getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Integer teacherId) {
        this.teacherId = teacherId;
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
        if (!(o instanceof TeacherMatrixId)) return false;
        TeacherMatrixId that = (TeacherMatrixId) o;
        return Objects.equals(teacherId, that.teacherId) &&
               Objects.equals(matrixId, that.matrixId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(teacherId, matrixId);
    }
}
