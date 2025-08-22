package com.mehra.demo.salary.strategy;

import java.math.BigDecimal;

/** Default computation: base + bonus - deductions */
public class DefaultNetStrategy implements NetCalculationStrategy {
    @Override
    public BigDecimal compute(BigDecimal base, BigDecimal bonus, BigDecimal deductions) {
        return base.add(bonus).subtract(deductions);
    }
}
