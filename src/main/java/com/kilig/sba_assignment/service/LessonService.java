
package com.kilig.sba_assignment.service;


import com.kilig.sba_assignment.dto.request.LessonDTO;
import com.kilig.sba_assignment.model.Lesson;

import java.util.List;
import java.util.Optional;

public interface LessonService {
    List<Lesson> findAll();
    Optional<Lesson> findById(int id);
    Lesson save(Lesson lesson);
    void deleteById(int id);
    Lesson setLessonToGrade(int lessonId, int gradeId);
    Lesson updateLesson(LessonDTO lesson, int id);
}

