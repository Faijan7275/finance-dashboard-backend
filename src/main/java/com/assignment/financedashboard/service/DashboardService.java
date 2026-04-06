package com.assignment.financedashboard.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.assignment.financedashboard.dto.DashboardResponse;
import com.assignment.financedashboard.dto.FinancialRecordResponse;
import com.assignment.financedashboard.enums.RecordType;
import com.assignment.financedashboard.model.FinancialRecord;
import com.assignment.financedashboard.repository.FinancialRecordRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class DashboardService {

    private final FinancialRecordRepository recordRepo;
    private final FinancialRecordService recordService;

    public DashboardResponse getDashboard() {

        List<FinancialRecord> records = recordRepo.findAll();

        BigDecimal totalIncome = records.stream()
                .filter(r -> r.getType() == RecordType.INCOME)
                .map(FinancialRecord::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalExpense = records.stream()
                .filter(r -> r.getType() == RecordType.EXPENSE)
                .map(FinancialRecord::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal netBalance = totalIncome.subtract(totalExpense);

        List<FinancialRecordResponse> recent = records.stream()
                .sorted((a, b) -> b.getCreatedAt().compareTo(a.getCreatedAt()))
                .limit(5)
                .map(recordService::mapToResponse)
                .toList();

        Map<String, BigDecimal> categorySummary = records.stream()
                .filter(r -> r.getType() == RecordType.EXPENSE)
                .collect(Collectors.groupingBy(
                        FinancialRecord::getCategory,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                FinancialRecord::getAmount,
                                BigDecimal::add)));

        DashboardResponse response = new DashboardResponse();
        response.setTotalIncome(totalIncome);
        response.setTotalExpense(totalExpense);
        response.setNetBalance(netBalance);
        response.setRecentTransactions(recent);
        response.setCategorySummary(categorySummary);

        return response;
    }
}
