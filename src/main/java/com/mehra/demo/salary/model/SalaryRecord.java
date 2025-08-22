package com.mehra.demo.salary.model;

import java.math.BigDecimal;
import java.time.Instant;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "salary_records")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SalaryRecord {
    @Id
    private String id;
    @Indexed
    private String employeeId;
    private BigDecimal baseAmount;          // base salary for period
    private BigDecimal bonusAmount;         // bonus for period (optional)
    private BigDecimal deductions;          // total deductions
    private BigDecimal netAmount;           // computed = base + bonus - deductions
    private String period;                  // e.g. 2025-08 (YYYY-MM)
    private Instant createdAt;
    private String note;
}
