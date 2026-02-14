package com.student.management.service;

import com.student.management.dto.UserRequestDTO;
import com.student.management.dto.UserResponseDTO;
import com.student.management.entity.AppUser;
import com.student.management.exception.ResourceNotFoundException;
import com.student.management.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppUserService {

    private final AppUserRepository repository;
    private final PasswordEncoder passwordEncoder;

    // CREATE
    public UserResponseDTO createUser(UserRequestDTO request) {

        if (repository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists!");
        }

        AppUser user = new AppUser();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        AppUser savedUser = repository.save(user);

        return mapToResponse(savedUser);
    }

    // GET ALL
    public List<UserResponseDTO> getAllUsers() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // UPDATE
    public UserResponseDTO updateUser(Long id, UserRequestDTO request) {

        AppUser user = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        AppUser updatedUser = repository.save(user);

        return mapToResponse(updatedUser);
    }

    // DELETE
    public void deleteUser(Long id) {
        repository.deleteById(id);
    }

    // Mapper Method
    private UserResponseDTO mapToResponse(AppUser user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .role(user.getRole())
                .build();
    }
}
