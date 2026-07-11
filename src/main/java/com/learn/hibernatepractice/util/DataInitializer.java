package com.learn.hibernatepractice.util;


import com.learn.hibernatepractice.entity.User;
import com.learn.hibernatepractice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        if (userRepository.count() == 0) {

            User admin = User.builder()
                    .username("admin")
                    .email("admin@test.com")
                    .password(passwordEncoder.encode("admin123"))
                    .enabled(true)
                    .accountLocked(false)
                    .accountExpired(false)
                    .credentialsExpired(false)
                    .build();

            User user = User.builder()
                    .username("john")
                    .email("john@test.com")
                    .password(passwordEncoder.encode("password"))
                    .enabled(true)
                    .accountLocked(false)
                    .accountExpired(false)
                    .credentialsExpired(false)
                    .build();

            userRepository.save(admin);
            userRepository.save(user);

            System.out.println("Initial users inserted.");
        }
    }
}