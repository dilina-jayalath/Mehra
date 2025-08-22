package com.mehra.demo.employee.web.dto;

import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EmployeeResponse {
    private String id;
    private String code;
    private String firstName;
    private String lastName;
    private String email;
    private String position;
    private Double salary;
    private Instant hiredAt;
    private Boolean active;
    private String employmentType;
}
