package com.kilig.sba_assignment.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExamDTO {
    private String examTitle;
    private String examDescription;
    private int totalMarks;
    private int passingMarks;
    private int durationInMinutes;
    private LocalDateTime examDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
