package com.kilig.sba_assignment.dto.request;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LessonDTO {
    private int lessonId;
    private String lessonTitle;
    private int lessonOrder;
    private String lessonContent;
    private String learningObjectives;
    private String lessonCode;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
