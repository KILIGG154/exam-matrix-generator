package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.dto.request.TeacherMatrixDTO;
import com.kilig.sba_assignment.exception.DuplicateEntityException;
import com.kilig.sba_assignment.exception.EntityNotFoundException;
import com.kilig.sba_assignment.model.Matrix;
import com.kilig.sba_assignment.model.Teacher;
import com.kilig.sba_assignment.model.TeacherMatrix;
import com.kilig.sba_assignment.model.TeacherMatrixId;
import com.kilig.sba_assignment.repository.MatrixRepository;
import com.kilig.sba_assignment.repository.TeacherMatrixRepository;
import com.kilig.sba_assignment.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TeacherMatrixServiceImpl implements TeacherMatrixService {

    private final TeacherMatrixRepository teacherMatrixRepository;
    private final TeacherRepository teacherRepository;
    private final MatrixRepository matrixRepository;

    @Autowired
    public TeacherMatrixServiceImpl(
            TeacherMatrixRepository teacherMatrixRepository,
            TeacherRepository teacherRepository,
            MatrixRepository matrixRepository) {
        this.teacherMatrixRepository = teacherMatrixRepository;
        this.teacherRepository = teacherRepository;
        this.matrixRepository = matrixRepository;
    }

    @Override
    public List<TeacherMatrix> findAll() {
        return teacherMatrixRepository.findAll();
    }

    @Override
    public Optional<TeacherMatrix> findById(TeacherMatrixId id) {
        return teacherMatrixRepository.findById(id);
    }

    @Override
    @Transactional
    public TeacherMatrix assignTeacherToMatrix(int teacherId, int matrixId) {
        // Verify teacher exists
        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new EntityNotFoundException("Teacher not found with id: " + teacherId));

        // Verify matrix exists
        Matrix matrix = matrixRepository.findById(matrixId)
                .orElseThrow(() -> new EntityNotFoundException("Matrix not found with id: " + matrixId));

        // Check if assignment already exists
        Optional<TeacherMatrix> existing = teacherMatrixRepository.findByIdTeacherIdAndIdMatrixId(teacherId, matrixId);
        if (existing.isPresent()) {
            throw new DuplicateEntityException("Teacher is already assigned to this matrix");
        }

        // Create new assignment with composite key
        TeacherMatrix teacherMatrix = new TeacherMatrix(teacher, matrix);
        teacherMatrix.setAssignedAt(LocalDateTime.now());
        teacherMatrix.setCreatedAt(LocalDateTime.now());

        // Save the assignment
        return teacherMatrixRepository.save(teacherMatrix);
    }

    @Override
    public List<TeacherMatrix> findByTeacherId(int teacherId) {
        return teacherMatrixRepository.findByIdTeacherId(teacherId);
    }

    @Override
    public List<TeacherMatrix> findByMatrixId(int matrixId) {
        return teacherMatrixRepository.findByIdMatrixId(matrixId);
    }

    @Override
    @Transactional
    public void deleteById(TeacherMatrixId id) {
        TeacherMatrix teacherMatrix = teacherMatrixRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("TeacherMatrix not found with id: " + id));

        teacherMatrixRepository.deleteById(id);
    }

    @Override
    @Transactional
    public void removeTeacherFromMatrix(int teacherId, int matrixId) {
        TeacherMatrix teacherMatrix = teacherMatrixRepository.findByIdTeacherIdAndIdMatrixId(teacherId, matrixId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No assignment found for teacher " + teacherId + " and matrix " + matrixId));

        deleteById(teacherMatrix.getId());
    }
}
