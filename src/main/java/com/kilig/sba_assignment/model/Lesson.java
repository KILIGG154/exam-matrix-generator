package com.kilig.sba_assignment.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = {"grade", "questions"})
@EqualsAndHashCode(exclude = {"grade", "questions"})
@Entity
@Table(name = "lesson")
public class Lesson {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "lesson_id")
    private Integer lessonId;

    @Column(name = "lesson_title")
    private String lessonTitle;

    @Column(name = "lesson_code")
    private String lessonCode;

    @Column(name = "lesson_order")
    private Integer lessonOrder;

    @Column(name = "lesson_content", length = 5000)
    private String lessonContent;

    @Column(name = "learning_objectives", length = 2000)
    private String learningObjectives;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "grade_id")
    @JsonIgnore
    private Grade grade;

    @OneToMany(mappedBy = "lesson", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Question> questions;
}
