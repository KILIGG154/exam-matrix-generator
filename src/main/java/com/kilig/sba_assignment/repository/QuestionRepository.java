package com.kilig.sba_assignment.repository;

import com.kilig.sba_assignment.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Integer> {
    Optional<Question> findByQuestionCode(Integer questionCode);
    Question findByQuestionId(Integer questionId);
    @Query("SELECT mq.question FROM MatrixQuestion mq " +
            "JOIN mq.matrix m " +
            "JOIN m.exams e " +
            "WHERE e.examId = :examId")
    List<Question> findQuestionsByExamId(@Param("examId") int examId);;
}
