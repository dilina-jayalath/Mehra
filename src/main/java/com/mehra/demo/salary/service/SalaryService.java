package com.mehra.demo.salary.service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mehra.demo.employee.service.EmployeeService;
import com.mehra.demo.salary.model.SalaryRecord;
import com.mehra.demo.salary.repository.SalaryRecordRepository;
import com.mehra.demo.salary.strategy.DefaultNetStrategy;
import com.mehra.demo.salary.strategy.NetCalculationStrategy;
import com.mehra.demo.salary.strategy.bonus.BonusStrategy;
import com.mehra.demo.salary.strategy.bonus.NoBonusStrategy;
import com.mehra.demo.salary.strategy.tax.FlatRateTaxStrategy;
import com.mehra.demo.salary.strategy.tax.TaxStrategy;
import com.mehra.demo.salary.web.dto.SalaryRecordRequest;
import com.mehra.demo.salary.web.dto.SalaryRecordResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class SalaryService {
    private final SalaryRecordRepository repository;
    private final EmployeeService employeeService; // to validate employee existence
    private final NetCalculationStrategy netStrategy = new DefaultNetStrategy(); // Strategy for net
    private final BonusStrategy bonusStrategy = new NoBonusStrategy(); // Strategy for bonus
    private final TaxStrategy taxStrategy = new FlatRateTaxStrategy(new java.math.BigDecimal("0.10")); // 10% tax

    public List<SalaryRecordResponse> history(String employeeId) {
        return repository.findByEmployeeIdOrderByPeriodDesc(employeeId).stream().map(this::toDto).collect(Collectors.toList());
    }

    public SalaryRecordResponse get(String id) {
        return toDto(repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Salary record not found")));
    }

    @Transactional
    public SalaryRecordResponse create(SalaryRecordRequest req) {
        // Validate employee exists
        employeeService.get(req.getEmployeeId());
        // Check duplicate period
        repository.findByEmployeeIdAndPeriod(req.getEmployeeId(), req.getPeriod()).ifPresent(r -> {
            throw new IllegalArgumentException("Salary record already exists for this period");
        });
    BigDecimal base = req.getBaseAmount();
    BigDecimal bonus = req.getBonusAmount() != null ? req.getBonusAmount() : bonusStrategy.bonus(base);
    BigDecimal deductions = req.getDeductions() == null ? BigDecimal.ZERO : req.getDeductions();
    BigDecimal tax = taxStrategy.tax(base.add(bonus));
    deductions = deductions.add(tax);
    BigDecimal net = netStrategy.compute(base, bonus, deductions);
        SalaryRecord record = SalaryRecord.builder()
                .employeeId(req.getEmployeeId())
                .period(req.getPeriod())
                .baseAmount(req.getBaseAmount())
                .bonusAmount(bonus)
                .deductions(deductions)
                .netAmount(net)
                .note(req.getNote())
                .createdAt(Instant.now())
                .build();
        SalaryRecord saved = repository.save(record);
        log.info("Created salary record id={} employee={} period={} net={}", saved.getId(), saved.getEmployeeId(), saved.getPeriod(), saved.getNetAmount());
        return toDto(saved);
    }

    @Transactional
    public SalaryRecordResponse update(String id, SalaryRecordRequest req) {
        SalaryRecord existing = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Salary record not found"));
        if(!existing.getEmployeeId().equals(req.getEmployeeId())) {
            throw new IllegalArgumentException("Cannot change employee for salary record");
        }
        if(!existing.getPeriod().equals(req.getPeriod())) {
            repository.findByEmployeeIdAndPeriod(req.getEmployeeId(), req.getPeriod()).ifPresent(r -> {
                throw new IllegalArgumentException("Salary record already exists for this new period");
            });
        }
    BigDecimal base = req.getBaseAmount();
    BigDecimal bonus = req.getBonusAmount() != null ? req.getBonusAmount() : bonusStrategy.bonus(base);
    BigDecimal deductions = req.getDeductions() == null ? BigDecimal.ZERO : req.getDeductions();
    BigDecimal tax = taxStrategy.tax(base.add(bonus));
    deductions = deductions.add(tax);
    BigDecimal net = netStrategy.compute(base, bonus, deductions);
        existing.setBaseAmount(req.getBaseAmount());
        existing.setBonusAmount(bonus);
        existing.setDeductions(deductions);
        existing.setNetAmount(net);
        existing.setPeriod(req.getPeriod());
        existing.setNote(req.getNote());
        SalaryRecord saved = repository.save(existing);
        log.info("Updated salary record id={}", id);
        return toDto(saved);
    }

    public void delete(String id) {
        repository.deleteById(id);
        log.warn("Deleted salary record id={}", id);
    }

    private SalaryRecordResponse toDto(SalaryRecord r) {
        return SalaryRecordResponse.builder()
                .id(r.getId())
                .employeeId(r.getEmployeeId())
                .baseAmount(r.getBaseAmount())
                .bonusAmount(r.getBonusAmount())
                .deductions(r.getDeductions())
                .netAmount(r.getNetAmount())
                .period(r.getPeriod())
                .createdAt(r.getCreatedAt())
                .note(r.getNote())
                .build();
    }
}
