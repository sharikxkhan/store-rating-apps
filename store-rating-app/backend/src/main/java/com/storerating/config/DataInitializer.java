package com.storerating.config;

import com.storerating.entity.User;
import com.storerating.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner initializeData() {
        return args -> {
            if (!userRepository.existsByEmail("admin@storerating.com")) {
                User admin = User.builder()
                        .name("System Administrator Account")
                        .email("admin@storerating.com")
                        .address("123 Admin Street, Admin City, Admin State")
                        .password(passwordEncoder.encode("Admin@123"))
                        .role(User.Role.ADMIN)
                        .build();
                java.util.Objects.requireNonNull(userRepository.save(admin), "Admin save failed");
                System.out.println("✅ Default admin created: admin@storerating.com / Admin@123");
            }
        };
    }
}
