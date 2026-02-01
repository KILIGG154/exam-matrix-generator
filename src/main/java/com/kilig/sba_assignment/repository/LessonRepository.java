package com.kilig.sba_assignment.repository;

import com.kilig.sba_assignment.model.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Integer> {
    Lesson findByLessonCode(String lessonCode);
    Optional<Lesson> findByLessonId(Integer lessonId);
}
