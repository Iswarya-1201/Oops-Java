package com.example.login.service;

import com.example.login.dto.RegisterForm;
import com.example.login.model.User;
import com.example.login.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Locale;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean emailExists(String email) {
        return userRepository.existsByEmail(normalize(email));
    }

    public void register(RegisterForm form) {
        User user = new User(
            form.getName().trim(),
            normalize(form.getEmail()),
            form.getCollegeName().trim(),
            passwordEncoder.encode(form.getPassword())
        );
        userRepository.save(user);
    }

    public User findByEmail(String email) {
        return userRepository.findByEmail(normalize(email))
            .orElseThrow(() -> new IllegalStateException("User not found"));
    }

    private String normalize(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
