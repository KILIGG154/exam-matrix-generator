package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.dto.request.TeacherMatrixDTO;
import com.kilig.sba_assignment.model.TeacherMatrix;
import com.kilig.sba_assignment.model.TeacherMatrixId;
import java.util.List;
import java.util.Optional;

public interface TeacherMatrixService {
    List<TeacherMatrix> findAll();
    Optional<TeacherMatrix> findById(TeacherMatrixId id);
    TeacherMatrix assignTeacherToMatrix(int teacherId, int matrixId);
    List<TeacherMatrix> findByTeacherId(int teacherId);
    List<TeacherMatrix> findByMatrixId(int matrixId);
    void deleteById(TeacherMatrixId id);
    void removeTeacherFromMatrix(int teacherId, int matrixId);
}
