package com.example.login;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.login.model.User;
import com.example.login.repository.UserRepository;

@SpringBootApplication
public class LoginLogoutApplication {

    public static void main(String[] args) {
        SpringApplication.run(LoginLogoutApplication.class, args);
    }

    // Insert a default user for testing (email: admin@example.com, password: admin123)
    @Bean
    CommandLineRunner init(UserRepository userRepository) {
        return args -> {
            if (userRepository.findByEmail("admin@example.com").isEmpty()) {
                User u = new User();
                u.setEmail("admin@example.com");
                u.setPassword("admin123"); // plaintext for demo; in prod hash the password
                u.setName("Administrator");
                userRepository.save(u);
            }
        };
    }
}
