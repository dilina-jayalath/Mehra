package com.mehra.demo.salary.strategy.bonus;

import java.math.BigDecimal;

public class PercentBonusStrategy implements BonusStrategy {
    private final BigDecimal percent; // e.g. 0.10 for 10%
    public PercentBonusStrategy(BigDecimal percent) { this.percent = percent; }
    @Override
    public BigDecimal bonus(BigDecimal base) { return base.multiply(percent); }
}
