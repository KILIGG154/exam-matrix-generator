package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.exception.DuplicateEntityException;
import com.kilig.sba_assignment.exception.EntityNotFoundException;
import com.kilig.sba_assignment.model.Matrix;
import com.kilig.sba_assignment.model.MatrixQuestion;
import com.kilig.sba_assignment.model.MatrixQuestionId;
import com.kilig.sba_assignment.model.Question;
import com.kilig.sba_assignment.repository.MatrixQuestionRepository;
import com.kilig.sba_assignment.repository.MatrixRepository;
import com.kilig.sba_assignment.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class MatrixQuestionServiceImpl implements MatrixQuestionService {
    private final MatrixQuestionRepository matrixQuestionRepository;
    private final MatrixRepository matrixRepository;
    private final QuestionRepository questionRepository;

    @Autowired
    public MatrixQuestionServiceImpl(
            MatrixQuestionRepository matrixQuestionRepository,
            MatrixRepository matrixRepository,
            QuestionRepository questionRepository) {
        this.matrixQuestionRepository = matrixQuestionRepository;
        this.matrixRepository = matrixRepository;
        this.questionRepository = questionRepository;
    }

    @Override
    public List<MatrixQuestion> findAll() {
        return matrixQuestionRepository.findAll();
    }

    @Override
    public Optional<MatrixQuestion> findById(MatrixQuestionId id) {
        return matrixQuestionRepository.findById(id);
    }

    @Override
    @Transactional
    public MatrixQuestion assignQuestionToMatrix(int matrixId, int questionId, int questionOrder) {
        // Verify matrix exists
        Matrix matrix = matrixRepository.findById(matrixId)
                .orElseThrow(() -> new EntityNotFoundException("Matrix not found with id: " + matrixId));

        // Verify question exists
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new EntityNotFoundException("Question not found with id: " + questionId));

        // Check if assignment already exists
        Optional<MatrixQuestion> existing = matrixQuestionRepository.findByIdMatrixIdAndIdQuestionId(matrixId, questionId);
        if (existing.isPresent()) {
            throw new DuplicateEntityException("Question is already assigned to this matrix");
        }

        // Create new assignment with composite key
        MatrixQuestion matrixQuestion = new MatrixQuestion(matrix, question, questionOrder);
        matrixQuestion.setAssignedAt(LocalDateTime.now());
        matrixQuestion.setCreatedAt(LocalDateTime.now());

        // Save the assignment
        MatrixQuestion saved = matrixQuestionRepository.save(matrixQuestion);

        // Update Matrix's totalQuestions count
        List<MatrixQuestion> matrixQuestions = matrixQuestionRepository.findByIdMatrixId(matrixId);
        matrix.setTotalQuestions(matrixQuestions.size());
        matrix.setUpdatedAt(LocalDateTime.now());
        matrixRepository.save(matrix);

        return saved;
    }

    @Override
    public List<MatrixQuestion> findByMatrixId(int matrixId) {
        return matrixQuestionRepository.findByIdMatrixId(matrixId);
    }

    @Override
    public List<MatrixQuestion> findByQuestionId(int questionId) {
        return matrixQuestionRepository.findByIdQuestionId(questionId);
    }

    @Override
    public List<MatrixQuestion> findByMatrixIdOrderByQuestionOrder(int matrixId) {
        return matrixQuestionRepository.findByIdMatrixIdOrderByQuestionOrderAsc(matrixId);
    }

    @Override
    @Transactional
    public void deleteById(MatrixQuestionId id) {
        MatrixQuestion matrixQuestion = matrixQuestionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("MatrixQuestion not found with id: " + id));

        matrixQuestionRepository.deleteById(id);

        // Update Matrix's totalQuestions count
        Optional<Matrix> matrix = matrixRepository.findById(matrixQuestion.getId().getMatrixId());
        matrix.ifPresent(m -> {
            List<MatrixQuestion> remainingQuestions = matrixQuestionRepository.findByIdMatrixId(m.getMatrixId());
            m.setTotalQuestions(remainingQuestions.size());
            m.setUpdatedAt(LocalDateTime.now());
            matrixRepository.save(m);
        });
    }

    @Override
    @Transactional
    public void removeQuestionFromMatrix(int matrixId, int questionId) {
        MatrixQuestion matrixQuestion = matrixQuestionRepository.findByIdMatrixIdAndIdQuestionId(matrixId, questionId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No assignment found for matrix " + matrixId + " and question " + questionId));

        deleteById(matrixQuestion.getId());
    }
}
