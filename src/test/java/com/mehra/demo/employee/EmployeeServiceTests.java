package com.mehra.demo.employee;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.Mockito;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.mehra.demo.employee.model.Employee;
import com.mehra.demo.employee.repository.EmployeeRepository;
import com.mehra.demo.employee.service.EmployeeService;
import com.mehra.demo.employee.web.dto.EmployeeRequest;

public class EmployeeServiceTests {
    private EmployeeRepository repository;
    private EmployeeService service;

    @BeforeEach
    void init() {
        repository = Mockito.mock(EmployeeRepository.class);
        service = new EmployeeService(repository);
    }

    @Test
    void createEmployee_ok() {
        EmployeeRequest req = EmployeeRequest.builder()
                .firstName("John").lastName("Doe").email("john@ex.com")
                .position("Dev").salary(BigDecimal.valueOf(50000))
                .build();
        when(repository.findByEmailIgnoreCase("john@ex.com")).thenReturn(Optional.empty());
        when(repository.save(any(Employee.class))).thenAnswer(inv -> {
            Employee e = inv.getArgument(0);
            e.setId("123");
            return e;
        });

        Employee created = service.create(req);
        assertEquals("123", created.getId());
        assertEquals("John", created.getFirstName());
    }

    @Test
    void createEmployee_duplicateEmail() {
        EmployeeRequest req = EmployeeRequest.builder()
                .firstName("John").lastName("Doe").email("john@ex.com")
                .position("Dev").salary(BigDecimal.valueOf(50000))
                .build();
        when(repository.findByEmailIgnoreCase("john@ex.com")).thenReturn(Optional.of(new Employee()));
    Exception ex = assertThrows(IllegalArgumentException.class, () -> service.create(req));
    assertTrue(ex.getMessage().toLowerCase().contains("email"));
    }

    @Test
    void activateDeactivate() {
        Employee e = new Employee();
        e.setId("1");
        e.setActive(false);
        when(repository.findById("1")).thenReturn(Optional.of(e));
        when(repository.save(e)).thenReturn(e);
        service.activate("1");
        assertTrue(e.getActive());
        e.setActive(true);
        service.deactivate("1");
        assertTrue(!e.getActive());
        verify(repository, Mockito.times(2)).save(e);
    }
}
