package com.dawan.medical_api.config;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.dawan.medical_api.entity.User;
import com.dawan.medical_api.repository.UserRepository;

@Component
public class DataInitializer {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.init-admin-password:adminpass}")
    private String initAdminPassword;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void init() {
        if (userRepository.findByUsername("admin").isEmpty()) {
            User ua = new User();
            ua.setUsername("admin");
            ua.setPassword(passwordEncoder.encode(initAdminPassword));
            userRepository.save(ua);
        }
    }
}
