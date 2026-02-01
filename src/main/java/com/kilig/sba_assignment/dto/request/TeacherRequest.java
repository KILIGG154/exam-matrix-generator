package com.kilig.sba_assignment.dto.request;

import com.kilig.sba_assignment.model.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeacherRequest {

    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private AccountStatus accountStatus = AccountStatus.ACTIVE;
}
