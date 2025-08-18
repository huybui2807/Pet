package com.example.pet.service.impl;

import com.example.pet.dto.request.UserRequest;
import com.example.pet.dto.response.UserResponse;
import com.example.pet.entity.Users;
import com.example.pet.exception.EmailAlreadyExistsException;
import com.example.pet.exception.UserNotFoundException;
import com.example.pet.mapper.UserMapper;
import com.example.pet.repository.UsersRepository;
import com.example.pet.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UsersRepository repo;
    private final UserMapper mapper;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(PasswordEncoder passwordEncoder, UsersRepository repo, UserMapper mapper) {
        this.passwordEncoder = passwordEncoder;
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public UserResponse create(@Valid UserRequest req) {
        String email = req.getEmail().trim().toLowerCase(); // TODO: Validate email here
        if (repo.existsByEmailIgnoreCase(email)) {
            throw new EmailAlreadyExistsException(email);
        }
        Users user = mapper.toEntity(req, passwordEncoder.encode(req.getPassword()));
        user.setEmail(email);
        try {
            Users saved = repo.save(user);
            return mapper.toResponse(saved);
        } catch (Exception e) {
            throw new EmailAlreadyExistsException(email); // Sua lai
        }
    }

    @Override
    public UserResponse getById(int id) {
        //validate input
        if(id <= 0 || id <= 0){
            throw new UserNotFoundException(id);
        }
        Users user = repo.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        return mapper.toResponse(user);
    }

    @Override
    public List<UserResponse> getAll() {
        return repo.findAll().stream().map(mapper::toResponse).toList();
    }

    @Override
    public UserResponse update(int id, UserRequest req) {
        Users user = repo.findById(id).orElseThrow(() -> new UserNotFoundException(id));

        // Encode password nếu có gửi lên; nếu không có -> để null
        String encoded = (req.getPassword() != null && !req.getPassword().isBlank())
                ? passwordEncoder.encode(req.getPassword())
                : null;

        mapper.update(user, req, encoded);     // gộp vào entity hiện có

        try {
            Users saved = repo.save(user);    // lưu SAU KHI merge
            return mapper.toResponse(saved);
        } catch (DataIntegrityViolationException e) {
            // Trùng email (vi phạm unique constraint)
            throw new EmailAlreadyExistsException ("Email already in use");
        }
    }

    @Override
    public void delete(int id) {
        Users user = repo.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        repo.delete(user);
    }
}