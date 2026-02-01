package com.kilig.sba_assignment.dto.request;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionDTO {
    private String questionText;
    private String correctAnswer;
    private int questionCode;
    private int mark;
    private String explanation;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
