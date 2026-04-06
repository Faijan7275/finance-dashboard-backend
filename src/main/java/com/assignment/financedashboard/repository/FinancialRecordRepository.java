package com.assignment.financedashboard.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assignment.financedashboard.model.FinancialRecord;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long>{

}
