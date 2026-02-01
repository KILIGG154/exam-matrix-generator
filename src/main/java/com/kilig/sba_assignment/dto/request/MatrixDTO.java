package com.kilig.sba_assignment.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatrixDTO {

    private String matrixName;
    private String matrixDescription;
    private int totalQuestions;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
