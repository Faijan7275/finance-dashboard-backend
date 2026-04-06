package com.assignment.financedashboard.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DashboardResponse {

    private BigDecimal totalIncome;
    private BigDecimal totalExpense;
    private BigDecimal netBalance;

    private List<FinancialRecordResponse> recentTransactions;

    private Map<String, BigDecimal> categorySummary;
}