package com.azaan.hamaralabs.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.azaan.hamaralabs.entity.Role;
import com.azaan.hamaralabs.entity.User;
import com.azaan.hamaralabs.repository.UserRepository;

@Configuration
public class DataInitializer {

    // registration only makes students, so create one admin the first time the app runs
    // (change this password after logging in)
    @Bean
    CommandLineRunner createAdmin(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            String email = "admin@hamaralabs.com";
            if (userRepository.existsByEmail(email)) {
                return;
            }

            User admin = new User();
            admin.setName("Admin");
            admin.setRollNo("ADMIN001");
            admin.setSchool("Digital ATL");
            admin.setEmail(email);
            admin.setPassword(passwordEncoder.encode("Admin@123"));
            admin.setRole(Role.ADMIN);
            userRepository.save(admin);

            System.out.println("Default admin created: " + email + " / Admin@123");
        };
    }
}
