package com.mehra.demo.employee.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

/**
 * Abstract base person demonstrating Abstraction & Inheritance.
 */
@Getter @Setter @SuperBuilder
@NoArgsConstructor @AllArgsConstructor
public abstract class Person {
    private String firstName;
    private String lastName;
    private String email;

    public String fullName() {
        return (firstName + " " + lastName).trim();
    }
}
