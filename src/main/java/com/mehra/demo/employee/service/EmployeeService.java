package com.mehra.demo.employee.service;

import java.time.Instant;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mehra.demo.employee.model.Employee;
import com.mehra.demo.employee.repository.EmployeeRepository;
import com.mehra.demo.employee.util.EmployeeCodeGenerator;
import com.mehra.demo.employee.web.dto.EmployeeRequest;
import com.mehra.demo.employee.model.EmploymentType;
import com.mehra.demo.employee.factory.EmployeeFactory;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeService {
    private final EmployeeRepository repository;

    public List<Employee> listAll() {
        List<Employee> list = repository.findAll();
        log.debug("Fetched {} employees", list.size());
        return list;
    }

    public Employee get(String id) {
        return repository.findById(id).orElseThrow(() -> {
            log.warn("Employee {} not found", id);
            return new IllegalArgumentException("Employee not found");
        });
    }

    @Transactional
    public Employee create(EmployeeRequest req) {
        repository.findByEmailIgnoreCase(req.getEmail()).ifPresent(e -> {
            log.warn("Attempt to create employee with duplicate email {}", req.getEmail());
            throw new IllegalArgumentException("Email already exists");
        });
    String code = EmployeeCodeGenerator.getInstance().nextCode();
    EmploymentType type = parseType(req.getEmploymentType());
    Employee e = EmployeeFactory.initialize(Employee.builder()
        .firstName(req.getFirstName())
        .lastName(req.getLastName())
        .email(req.getEmail())
        .code(code)
        .position(req.getPosition())
        .salary(req.getSalary().doubleValue())
        .hiredAt(Instant.now())
        .active(true)
        .employmentType(type)
        .build(), type);
        Employee saved = repository.save(e);
        log.info("Created employee id={} email={} position={}", saved.getId(), saved.getEmail(), saved.getPosition());
        return saved;
    }

    @Transactional
    public Employee update(String id, EmployeeRequest req) {
        Employee e = get(id);
        if(!e.getEmail().equalsIgnoreCase(req.getEmail())) {
            repository.findByEmailIgnoreCase(req.getEmail()).ifPresent(existing -> {
                log.warn("Attempt to update employee {} to duplicate email {}", id, req.getEmail());
                throw new IllegalArgumentException("Email already exists");
            });
        }
        e.setFirstName(req.getFirstName());
        e.setLastName(req.getLastName());
        e.setEmail(req.getEmail());
        e.setPosition(req.getPosition());
    e.setSalary(req.getSalary().doubleValue());
    e.setEmploymentType(parseType(req.getEmploymentType()));
        Employee saved = repository.save(e);
        log.info("Updated employee id={}", id);
        return saved;
    }

    @Transactional
    public void deactivate(String id) {
        Employee e = get(id);
        e.setActive(false);
    repository.save(e);
    log.info("Deactivated employee id={}", id);
    }

    @Transactional
    public void activate(String id) {
        Employee e = get(id);
        e.setActive(true);
        repository.save(e);
        log.info("Activated employee id={}", id);
    }

    public void delete(String id) {
        repository.deleteById(id);
        log.info("Deleted employee id={}", id);
    }

    private EmploymentType parseType(String raw) {
        if(raw == null || raw.isBlank()) return EmploymentType.FULL_TIME;
        try { return EmploymentType.valueOf(raw.toUpperCase()); } catch (Exception e) { return EmploymentType.FULL_TIME; }
    }
}
