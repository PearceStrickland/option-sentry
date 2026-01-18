package com.pearcestock.option_sentry.user.service;

import com.pearcestock.option_sentry.user.api.CreateUserRequest;
import com.pearcestock.option_sentry.user.api.UserResponse;
import com.pearcestock.option_sentry.user.domain.User;
import com.pearcestock.option_sentry.user.repo.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse create(CreateUserRequest req) {
        if (userRepository.existsByEmail(req.email())) {
            throw new UserAlreadyExistsException("Email already in use");
        }

        String hash = encoder.encode(req.password());
        User saved = userRepository.save(new User(req.email(), hash));
        return new UserResponse(saved.getId(), saved.getEmail(), saved.getCreatedAt());
    }

    public UserResponse getById(long id) {
        User u = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        return new UserResponse(u.getId(), u.getEmail(), u.getCreatedAt());
    }
}