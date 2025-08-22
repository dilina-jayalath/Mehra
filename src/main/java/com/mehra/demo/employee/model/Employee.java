package com.mehra.demo.employee.model;

import java.time.Instant;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Document(collection = "employees")
@Getter @Setter @SuperBuilder
@AllArgsConstructor @NoArgsConstructor
public class Employee extends Person {
    @Id
    private String id;
    /** Human readable code generated via Singleton generator e.g. EMP-0001 */
    private String code;
    private String position;
    private Double salary;
    private Instant hiredAt;
    private Boolean active;
    private EmploymentType employmentType;
}

