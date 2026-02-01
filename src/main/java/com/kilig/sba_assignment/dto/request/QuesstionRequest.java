package com.kilig.sba_assignment.dto.request;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class QuesstionRequest {
    private String questionText;
    private int questionCode;
    private String correctAnswer;
    private int mark;
    private String explanation;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
