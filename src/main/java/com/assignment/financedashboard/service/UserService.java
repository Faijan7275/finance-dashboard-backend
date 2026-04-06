package com.assignment.financedashboard.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.assignment.financedashboard.dto.UserRequest;
import com.assignment.financedashboard.dto.UserResponse;
import com.assignment.financedashboard.enums.Status;
import com.assignment.financedashboard.exception.ResourceNotFoundException;
import com.assignment.financedashboard.model.User;
import com.assignment.financedashboard.repository.UserRepository;

import lombok.AllArgsConstructor;

@Service
@Transactional
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    public UserResponse createUser(UserRequest request) {

        String email = request.getEmail().toLowerCase();

        if (userRepo.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Email already exists.");
        }

        User user = new User();
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        user.setStatus(Status.ACTIVE);
        user.setCreatedAt(LocalDateTime.now());

        return mapTo(userRepo.save(user));
    }

    public UserResponse updateUser(Long id, UserRequest request) {

        User existingUser = userRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        String email = request.getEmail().toLowerCase();

        Optional<User> existing = userRepo.findByEmail(email);

        if (existing.isPresent() && !existing.get().getId().equals(id)) {
            throw new IllegalArgumentException("Email already exists.");
        }

        existingUser.setEmail(email);
        existingUser.setPassword(passwordEncoder.encode(request.getPassword()));
        existingUser.setRole(request.getRole());

        return mapTo(userRepo.save(existingUser));
    }

    public UserResponse getUser(Long userId) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return mapTo(user);
    }

    public List<UserResponse> getAllUsers() {

        return userRepo.findAll()
                .stream()
                .map(this::mapTo)
                .toList();
    }

    public void deleteUser(Long userId) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        userRepo.delete(user);
    }

    private UserResponse mapTo(User user) {

        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        response.setStatus(user.getStatus());
        response.setCreatedAt(user.getCreatedAt());

        return response;
    }
}