package com.mehra.demo.employee.util;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Singleton Pattern: Generates sequential human-readable employee codes.
 */
public final class EmployeeCodeGenerator {
    private static final EmployeeCodeGenerator INSTANCE = new EmployeeCodeGenerator();
    private final AtomicInteger counter = new AtomicInteger(0);
    private EmployeeCodeGenerator() {}
    public static EmployeeCodeGenerator getInstance() { return INSTANCE; }
    public String nextCode() { return String.format("EMP-%04d", counter.incrementAndGet()); }
}
