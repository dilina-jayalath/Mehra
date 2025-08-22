package com.mehra.demo.employee.factory;

import com.mehra.demo.employee.model.Employee;
import com.mehra.demo.employee.model.EmploymentType;

/** Factory Pattern: centralizes creation logic for Employee defaults */
public final class EmployeeFactory {
    private EmployeeFactory() {}

    public static Employee initialize(Employee e, EmploymentType type) {
        // Example: adjust starting salary or fields based on type
        if(type == EmploymentType.PART_TIME && e.getSalary() != null) {
            e.setSalary(e.getSalary() * 0.5); // simplistic example
        } else if(type == EmploymentType.CONTRACTOR && e.getSalary() != null) {
            e.setSalary(e.getSalary() * 1.2);
        }
        e.setEmploymentType(type);
        return e;
    }
}
