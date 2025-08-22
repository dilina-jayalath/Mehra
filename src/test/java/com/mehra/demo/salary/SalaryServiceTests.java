package com.mehra.demo.salary;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.Mockito;
import static org.mockito.Mockito.when;

import com.mehra.demo.employee.model.Employee;
import com.mehra.demo.employee.service.EmployeeService;
import com.mehra.demo.salary.model.SalaryRecord;
import com.mehra.demo.salary.repository.SalaryRecordRepository;
import com.mehra.demo.salary.service.SalaryService;
import com.mehra.demo.salary.web.dto.SalaryRecordRequest;

public class SalaryServiceTests {

    private SalaryRecordRepository repository;
    private EmployeeService employeeService;
    private SalaryService salaryService;

    @BeforeEach
    void init() {
        repository = Mockito.mock(SalaryRecordRepository.class);
        employeeService = Mockito.mock(EmployeeService.class);
        salaryService = new SalaryService(repository, employeeService);
    }

    @Test
    void create_ok() {
        SalaryRecordRequest req = SalaryRecordRequest.builder()
                .employeeId("emp1").period("2025-08")
                .baseAmount(BigDecimal.valueOf(1000))
                .bonusAmount(BigDecimal.valueOf(200))
                .deductions(BigDecimal.valueOf(50))
                .build();
        when(employeeService.get("emp1")).thenReturn(new Employee());
        when(repository.findByEmployeeIdAndPeriod("emp1", "2025-08")).thenReturn(Optional.empty());
        when(repository.save(any(SalaryRecord.class))).thenAnswer(inv -> {
            SalaryRecord sr = inv.getArgument(0);
            sr.setId("sal1");
            return sr;
        });
        var resp = salaryService.create(req);
        assertEquals("sal1", resp.getId());
        assertEquals(BigDecimal.valueOf(1150), resp.getNetAmount());
    }

    @Test
    void duplicatePeriod() {
        SalaryRecordRequest req = SalaryRecordRequest.builder()
                .employeeId("emp1").period("2025-08")
                .baseAmount(BigDecimal.valueOf(1000))
                .build();
        when(employeeService.get("emp1")).thenReturn(new Employee());
        when(repository.findByEmployeeIdAndPeriod("emp1", "2025-08")).thenReturn(Optional.of(new SalaryRecord()));
        assertThrows(IllegalArgumentException.class, () -> salaryService.create(req));
    }
}
