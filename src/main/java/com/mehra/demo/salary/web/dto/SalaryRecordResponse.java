package com.mehra.demo.salary.web.dto;

import java.math.BigDecimal;
import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SalaryRecordResponse {
    private String id;
    private String employeeId;
    private BigDecimal baseAmount;
    private BigDecimal bonusAmount;
    private BigDecimal deductions;
    private BigDecimal netAmount;
    private String period;
    private Instant createdAt;
    private String note;
}
