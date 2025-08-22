package com.mehra.demo.salary.strategy;

import java.math.BigDecimal;

/** Strategy Pattern interface for net salary calculation variations */
public interface NetCalculationStrategy {
    BigDecimal compute(BigDecimal base, BigDecimal bonus, BigDecimal deductions);
}
