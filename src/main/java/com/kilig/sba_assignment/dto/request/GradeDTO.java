package com.kilig.sba_assignment.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GradeDTO {
    private String gradeName;
    private String gradeDescription;
    private String gradeLevel;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
