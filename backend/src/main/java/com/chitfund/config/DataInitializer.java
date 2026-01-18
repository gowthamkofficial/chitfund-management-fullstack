package com.chitfund.config;

import com.chitfund.entity.User;
import com.chitfund.entity.User.Role;
import com.chitfund.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class DataInitializer {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner initializeData() {
        return args -> {
            // Create default admin user if it doesn't exist
            String adminEmail = "admin@chitfund.com";
            
            if (!userRepository.existsByEmail(adminEmail)) {
                User adminUser = User.builder()
                        .name("Admin User")
                        .email(adminEmail)
                        .password(passwordEncoder.encode("Admin@123"))
                        .role(Role.ADMIN)
                        .isActive(true)
                        .build();
                
                userRepository.save(adminUser);
                log.info("✅ Default admin user created successfully!");
                log.info("📧 Email: admin@chitfund.com");
                log.info("🔑 Password: Admin@123");
                log.info("⚠️  Please change this password after first login!");
            } else {
                log.info("ℹ️  Admin user already exists. Skipping initialization.");
            }
        };
    }
}
