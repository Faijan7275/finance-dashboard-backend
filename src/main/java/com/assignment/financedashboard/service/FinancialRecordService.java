package com.assignment.financedashboard.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.assignment.financedashboard.dto.FinancialRecordRequest;
import com.assignment.financedashboard.dto.FinancialRecordResponse;
import com.assignment.financedashboard.exception.ResourceNotFoundException;
import com.assignment.financedashboard.model.FinancialRecord;
import com.assignment.financedashboard.model.User;
import com.assignment.financedashboard.repository.FinancialRecordRepository;
import com.assignment.financedashboard.repository.UserRepository;

import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class FinancialRecordService {

    private final FinancialRecordRepository recordRepo;
    private final UserRepository userRepo;

    public FinancialRecordResponse createRecord(FinancialRecordRequest request) {

        User user = userRepo.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        FinancialRecord record = new FinancialRecord();
        record.setAmount(request.getAmount());
        record.setType(request.getType());
        record.setCategory(request.getCategory());
        record.setDate(request.getDate());
        record.setNote(request.getNote());
        record.setCreatedBy(user);
        record.setCreatedAt(LocalDateTime.now());

        return mapToResponse(recordRepo.save(record));
    }

    public List<FinancialRecordResponse> getAllRecords() {
        return recordRepo.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public FinancialRecordResponse getRecord(Long id) {

        FinancialRecord record = recordRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Record not found"));

        return mapToResponse(record);
    }

    public FinancialRecordResponse updateRecord(Long id, FinancialRecordRequest request) {

        FinancialRecord record = recordRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Record not found"));

        record.setAmount(request.getAmount());
        record.setType(request.getType());
        record.setCategory(request.getCategory());
        record.setDate(request.getDate());
        record.setNote(request.getNote());

        return mapToResponse(recordRepo.save(record));
    }

    public void deleteRecord(Long id) {

        FinancialRecord record = recordRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Record not found"));

        recordRepo.delete(record);
    }

    public FinancialRecordResponse mapToResponse(FinancialRecord record) {

        FinancialRecordResponse response = new FinancialRecordResponse();
        response.setId(record.getId());
        response.setAmount(record.getAmount());
        response.setType(record.getType());
        response.setCategory(record.getCategory());
        response.setDate(record.getDate());
        response.setNote(record.getNote());
        response.setCreatedAt(record.getCreatedAt());
        response.setCreatedBy(record.getCreatedBy().getEmail());

        return response;
    }
}