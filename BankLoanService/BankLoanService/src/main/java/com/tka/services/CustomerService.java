package com.tka.services;
import com.tka.dto.RegisterForm;
import com.tka.model.*;
import com.tka.repo.CustomerRepo;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
    @Autowired private CustomerRepo customerRepo;
    @Autowired private PasswordEncoder passwordEncoder;

    public Customer register(RegisterForm form) {
        String username = normalize(form.getUsername());
        String email = normalize(form.getEmail());
        if (!form.getPassword().equals(form.getConfirmPassword())) throw new IllegalArgumentException("Passwords do not match.");
        if (form.getPassword().getBytes(StandardCharsets.UTF_8).length > 72) throw new IllegalArgumentException("Password exceeds the 72-byte limit.");
        if (customerRepo.existsByUsername(username)) throw new IllegalArgumentException("Username is already registered.");
        if (customerRepo.existsByEmail(email)) throw new IllegalArgumentException("Email is already registered.");
        Customer customer = new Customer();
        customer.setName(form.getName().trim()); customer.setEmail(email);
        customer.setMobile(form.getMobile()); customer.setUsername(username);
        customer.setPassword(passwordEncoder.encode(form.getPassword()));
        customer.setRole(Role.CUSTOMER);
        return customerRepo.save(customer);
    }
    public Optional<Customer> verifyLogin(String username, String password, Role role) {
        if (password == null || password.getBytes(StandardCharsets.UTF_8).length > 72) return Optional.empty();
        return customerRepo.findByUsername(normalize(username))
                .filter(customer -> customer.getRole() == role && passwordEncoder.matches(password, customer.getPassword()));
    }
    public Optional<Customer> findById(Long id) { return customerRepo.findById(id); }
    public static String normalize(String value) { return value == null ? "" : value.trim().toLowerCase(Locale.ROOT); }
}
