package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.dto.request.LessonDTO;
import com.kilig.sba_assignment.model.Grade;
import com.kilig.sba_assignment.model.Lesson;
import com.kilig.sba_assignment.repository.GradeRepository;
import com.kilig.sba_assignment.repository.LessonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class LessonServiceImpl implements LessonService {
    private final LessonRepository lessonRepository;

    @Autowired
    private GradeRepository gradeRepository;

    @Autowired
    public LessonServiceImpl(LessonRepository lessonRepository) {
        this.lessonRepository = lessonRepository;
    }

    @Override
    public List<Lesson> findAll() {
        return lessonRepository.findAll();
    }

    @Override
    public Optional<Lesson> findById(int id) {
        return lessonRepository.findByLessonId(id);
    }

    @Override
    public Lesson save(Lesson lesson) {
        Lesson newLesson = new Lesson();
        newLesson.setLessonTitle(lesson.getLessonTitle());
        newLesson.setLessonContent(lesson.getLessonContent());
        newLesson.setLessonOrder(lesson.getLessonOrder());
        newLesson.setLearningObjectives(lesson.getLearningObjectives());
        newLesson.setLessonCode(lesson.getLessonCode());
        newLesson.setCreatedAt(LocalDateTime.now());
        newLesson.setUpdatedAt(LocalDateTime.now());
        return lessonRepository.save(newLesson);
    }

    @Override
    public void deleteById(int id) {
        lessonRepository.deleteById(id);
    }

    @Override
    public Lesson setLessonToGrade(int lessonId, int gradeId) {
        Optional<Lesson> lessonOpt = lessonRepository.findByLessonId(lessonId);
        Grade grade = gradeRepository.findByGradeId(gradeId);

        if (lessonOpt.isPresent()  && grade != null) {
            Lesson lesson = lessonOpt.get();
            lesson.setGrade(grade);
            return lessonRepository.save(lesson);
        }
        return null;
    }

    @Override
    public Lesson updateLesson(LessonDTO lesson, int id) {
        Lesson existingLesson = lessonRepository.findById(id).orElseThrow(() -> new RuntimeException("Lesson not found"));
        existingLesson.setLessonTitle(lesson.getLessonTitle());
        existingLesson.setLessonContent(lesson.getLessonContent());
        existingLesson.setLessonOrder(lesson.getLessonOrder());
        existingLesson.setLearningObjectives(lesson.getLearningObjectives());
        existingLesson.setUpdatedAt(LocalDateTime.now());
        return lessonRepository.save(existingLesson);
    }
}
