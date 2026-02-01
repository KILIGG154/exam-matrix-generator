package com.kilig.sba_assignment.repository;

import com.kilig.sba_assignment.model.TeacherMatrix;
import com.kilig.sba_assignment.model.TeacherMatrixId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeacherMatrixRepository extends JpaRepository<TeacherMatrix, TeacherMatrixId> {
    Optional<TeacherMatrix> findByIdTeacherIdAndIdMatrixId(Integer teacherId, Integer matrixId);
    List<TeacherMatrix> findByIdTeacherId(Integer teacherId);
    List<TeacherMatrix> findByIdMatrixId(Integer matrixId);
    void deleteByIdTeacherIdAndIdMatrixId(Integer teacherId, Integer matrixId);
}
