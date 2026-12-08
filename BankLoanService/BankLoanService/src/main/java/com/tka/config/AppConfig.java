package com.tka.config;
import com.tka.model.*;
import com.tka.repo.CustomerRepo;
import com.tka.services.CustomerService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AppConfig {
    @Bean public PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }
    @Bean
    CommandLineRunner seedUsers(CustomerRepo repo, PasswordEncoder encoder,
            @Value("${bank.admin.username}") String adminUsername,
            @Value("${bank.admin.password}") String adminPassword,
            @Value("${bank.demo.seed}") boolean demo) {
        return args -> {
            String username = CustomerService.normalize(adminUsername);
            if (username.isBlank() || adminPassword.length() < 8 || adminPassword.getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 72)
                throw new IllegalArgumentException("Configure a valid admin username and password (8–72 bytes).");
            if (repo.findByUsername(username).isEmpty()) {
                Customer admin = new Customer(); admin.setName("Loan Administrator"); admin.setUsername(username);
                admin.setEmail("admin@bankloan.example"); admin.setMobile("0000000000");
                admin.setRole(Role.ADMIN); admin.setPassword(encoder.encode(adminPassword)); repo.save(admin);
            } else if (repo.findByUsername(username).orElseThrow().getRole() != Role.ADMIN) {
                throw new IllegalStateException("Configured admin username belongs to a customer.");
            }
            if (demo && !repo.existsByUsername("demo") && !repo.existsByEmail("demo@bankloan.example")) {
                Customer customer = new Customer(); customer.setName("Demo Customer"); customer.setUsername("demo");
                customer.setEmail("demo@bankloan.example"); customer.setMobile("9999999999");
                customer.setRole(Role.CUSTOMER); customer.setPassword(encoder.encode("Demo@123")); repo.save(customer);
            }
        };
    }
}
