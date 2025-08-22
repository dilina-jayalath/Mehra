package com.mehra.demo.salary.web;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mehra.demo.salary.service.SalaryService;
import com.mehra.demo.salary.web.dto.SalaryRecordRequest;
import com.mehra.demo.salary.web.dto.SalaryRecordResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/salaries")
@RequiredArgsConstructor
@Slf4j
public class SalaryController {

    private final SalaryService salaryService;

    @GetMapping("/employee/{employeeId}")
    public List<SalaryRecordResponse> history(@PathVariable String employeeId) {
        log.debug("Fetching salary history for {}", employeeId);
        return salaryService.history(employeeId);
    }

    @GetMapping("/{id}")
    public SalaryRecordResponse one(@PathVariable String id) { return salaryService.get(id); }

    @PostMapping
    public ResponseEntity<SalaryRecordResponse> create(@Valid @RequestBody SalaryRecordRequest req) {
        SalaryRecordResponse created = salaryService.create(req);
        return ResponseEntity.created(URI.create("/api/salaries/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public SalaryRecordResponse update(@PathVariable String id, @Valid @RequestBody SalaryRecordRequest req) {
        return salaryService.update(id, req);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        salaryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
