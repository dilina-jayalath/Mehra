package com.mehra.demo.salary.strategy.bonus;

import java.math.BigDecimal;

public class NoBonusStrategy implements BonusStrategy {
    @Override
    public BigDecimal bonus(BigDecimal base) { return BigDecimal.ZERO; }
}
