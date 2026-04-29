package com.cguzman.apps.billar_service.service;

import com.cguzman.apps.billar_service.config.JwtService;
import com.cguzman.apps.billar_service.dto.UserRequest;
import com.cguzman.apps.billar_service.dto.UserResponse;
import com.cguzman.apps.billar_service.exception.RecursoNotFoundException;
import com.cguzman.apps.billar_service.exception.RecursoNotFoundStringException;
import com.cguzman.apps.billar_service.mapper.UserMapper;
import com.cguzman.apps.billar_service.model.User;
import com.cguzman.apps.billar_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public @Nullable List<UserResponse> findAll() {
        List<User> users = (List<User>) userRepository.findAll();
        List<UserResponse> userResponses = new ArrayList<>();
        users.forEach(user -> {
            UserResponse userResponse = userMapper.toResponse(user);
            userResponses.add(userResponse);
        });
        return userResponses;
    }

    public @Nullable UserResponse findById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RecursoNotFoundException("user", id));
        return userMapper.toResponse(user);
    }

    public @Nullable UserResponse create(UserRequest userRequest) {
        userRequest.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        User user = userRepository.save(userMapper.toEntity(userRequest));
        return userMapper.toResponse(user);
    }

    public @Nullable Map<String,String>  login(UserRequest userRequest) {
        User user = userRepository.findByName(userRequest.getName())
                .orElseThrow(() -> new RecursoNotFoundStringException("user", userRequest.getName()));

        if(!passwordEncoder.matches(userRequest.getPassword(), user.getPassword())){
            throw new RuntimeException("Credenciales incorrectas");
        }

        String token = jwtService.generateToken(user.getName());
        return Map.of("token", token);
    }
}
