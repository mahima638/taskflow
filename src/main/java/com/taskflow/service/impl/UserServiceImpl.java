package com.taskflow.service.impl;

import java.util.Optional;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;

import com.taskflow.dto.RegisterRequest;
import com.taskflow.entity.User;
import com.taskflow.enums.Role;
import com.taskflow.exceptions.EmailAlreadyExistsExceptions;
import com.taskflow.repository.UserRepository;
import com.taskflow.service.UserService;
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;
    public UserServiceImpl(UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

this.userRepository = userRepository;
this.passwordEncoder = passwordEncoder;
}

    @Override
    public void registerUser(RegisterRequest request) {

        Optional<User> existingUser =
                userRepository.findByEmail(request.getEmail());

        if (existingUser.isPresent()) {
            throw new EmailAlreadyExistsExceptions("Email already exists");
        }
        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER);

        userRepository.save(user);
        }
    }
