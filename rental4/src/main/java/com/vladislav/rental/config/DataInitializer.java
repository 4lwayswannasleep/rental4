package com.vladislav.rental.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.vladislav.rental.entity.User;
import com.vladislav.rental.repository.UserRepository;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initUsers(UserRepository userRepo, PasswordEncoder encoder) {
        return args -> {
            if (userRepo.findByUsername("admin").isEmpty()) {
                String pwd = encoder.encode("admin"); // пароль admin
                userRepo.save(new User("admin", pwd, "ROLE_ADMIN"));
                System.out.println("Created default admin/admin");
            }
            if (userRepo.findByUsername("user").isEmpty()) {
                String pwd2 = encoder.encode("user");
                userRepo.save(new User("user", pwd2, "ROLE_USER"));
                System.out.println("Created default user/user");
            }
        };
    }
    @Bean
public CommandLineRunner testUsers(UserRepository repo) {
    return args -> {
        repo.findAll().forEach(u -> {
        System.out.println("User: " + u.getUsername() + " | Role: " + u.getRole());
        });
    };
}

}
