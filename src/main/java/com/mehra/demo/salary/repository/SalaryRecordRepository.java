package com.mehra.demo.salary.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.mehra.demo.salary.model.SalaryRecord;

@Repository
public interface SalaryRecordRepository extends MongoRepository<SalaryRecord, String> {
    List<SalaryRecord> findByEmployeeIdOrderByPeriodDesc(String employeeId);
    Optional<SalaryRecord> findByEmployeeIdAndPeriod(String employeeId, String period);
}
