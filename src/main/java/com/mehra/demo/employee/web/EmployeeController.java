package com.mehra.demo.employee.web;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mehra.demo.employee.model.Employee;
import com.mehra.demo.employee.service.EmployeeService;
import com.mehra.demo.employee.web.dto.EmployeeRequest;
import com.mehra.demo.employee.web.dto.EmployeeResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
@Slf4j
public class EmployeeController {
    private final EmployeeService service;

    @GetMapping
    public List<EmployeeResponse> all() {
    log.debug("GET /api/employees");
    return service.listAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public EmployeeResponse one(@PathVariable String id) { return toDto(service.get(id)); }

    @PostMapping
    public ResponseEntity<EmployeeResponse> create(@Valid @RequestBody EmployeeRequest req) {
    log.info("Creating employee email={}", req.getEmail());
        Employee created = service.create(req);
        return ResponseEntity.created(URI.create("/api/employees/" + created.getId())).body(toDto(created));
    }

    @PutMapping("/{id}")
    public EmployeeResponse update(@PathVariable String id, @Valid @RequestBody EmployeeRequest req) {
    log.info("Updating employee id={}", id);
        return toDto(service.update(id, req));
    }

    @PutMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivate(@PathVariable String id) {
    log.info("Deactivating employee id={}", id);
        service.deactivate(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/activate")
    public ResponseEntity<Void> activate(@PathVariable String id) {
    log.info("Activating employee id={}", id);
        service.activate(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
    log.warn("Deleting employee id={}", id);
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    private EmployeeResponse toDto(Employee e) {
        return EmployeeResponse.builder()
                .id(e.getId())
                .code(e.getCode())
                .firstName(e.getFirstName())
                .lastName(e.getLastName())
                .email(e.getEmail())
                .position(e.getPosition())
                .salary(e.getSalary())
                .hiredAt(e.getHiredAt())
                .active(e.getActive())
                .employmentType(e.getEmploymentType() != null ? e.getEmploymentType().name() : null)
                .build();
    }
}
