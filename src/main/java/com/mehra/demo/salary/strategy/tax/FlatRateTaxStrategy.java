package com.mehra.demo.salary.strategy.tax;

import java.math.BigDecimal;

public class FlatRateTaxStrategy implements TaxStrategy {
    private final BigDecimal rate; // e.g. 0.15
    public FlatRateTaxStrategy(BigDecimal rate) { this.rate = rate; }
    @Override
    public BigDecimal tax(BigDecimal gross) { return gross.multiply(rate); }
}
