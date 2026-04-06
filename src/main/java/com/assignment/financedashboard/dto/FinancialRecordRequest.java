package com.assignment.financedashboard.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.assignment.financedashboard.enums.RecordType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FinancialRecordRequest {
	
	@NotNull(message="Amount is needed.")
	private BigDecimal amount;
	
	@NotNull(message= "Type of financial record is needed.")
	private RecordType type;
	
	@NotBlank(message= "Category is needed.")
	private String category;
	
	@NotNull(message= "Financial record date is needed.")
	private LocalDate date;	
	
	@Size(max=200,message="Note can be 200 characters.")
	private String note;
	
	@NotNull(message= "User ID is needed.")
	private Long userId;

}
