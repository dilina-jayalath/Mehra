package com.mehra.demo.salary.strategy.bonus;

import java.math.BigDecimal;

public interface BonusStrategy {
    BigDecimal bonus(BigDecimal base);
}
