package com.kilig.sba_assignment.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubjectDTO {

    private String subjectName;
    private String subjectCode;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;
}
