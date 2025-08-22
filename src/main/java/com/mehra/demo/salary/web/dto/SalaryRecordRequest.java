package com.mehra.demo.salary.web.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SalaryRecordRequest {
    @NotBlank
    private String employeeId;
    // Format: YYYY-MM
    @NotBlank
    private String period;
    @NotNull @DecimalMin(value = "0.0", inclusive = true)
    private BigDecimal baseAmount;
    @DecimalMin(value = "0.0", inclusive = true)
    private BigDecimal bonusAmount;
    @DecimalMin(value = "0.0", inclusive = true)
    private BigDecimal deductions;
    private String note;
}
