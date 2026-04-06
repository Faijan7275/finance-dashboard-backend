package com.assignment.financedashboard.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.assignment.financedashboard.enums.RecordType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class FinancialRecord {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@NotNull
	@Column(nullable=false)
	private BigDecimal amount;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable=false)
	private RecordType type;
	
	@Column(nullable=false)
	private String category;
	
	@Column(nullable=false)
	private LocalDate date;	
	
	private String note;
	
	@ManyToOne
	@JoinColumn(name="user_id",nullable=false)
	private User createdBy;
	
	@Column(nullable=false)
	private LocalDateTime createdAt;

}
