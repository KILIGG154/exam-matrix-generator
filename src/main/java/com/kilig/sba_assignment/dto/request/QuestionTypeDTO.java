package com.kilig.sba_assignment.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class QuestionTypeDTO {
    private String typeName;
    private String typeDescription;
}
