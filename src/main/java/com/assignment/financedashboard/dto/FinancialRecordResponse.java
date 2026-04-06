package com.assignment.financedashboard.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.assignment.financedashboard.enums.RecordType;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FinancialRecordResponse {
	
	private Long id;
	
	private BigDecimal amount;
	
	private RecordType type;
	
	private String category;
	
	private LocalDate date;	
	
	private String note;
	
	private String createdBy;
	
	private LocalDateTime createdAt;

}
