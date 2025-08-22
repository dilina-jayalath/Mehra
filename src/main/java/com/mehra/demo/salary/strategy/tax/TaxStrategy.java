package com.mehra.demo.salary.strategy.tax;

import java.math.BigDecimal;

public interface TaxStrategy {
    BigDecimal tax(BigDecimal gross);
}
