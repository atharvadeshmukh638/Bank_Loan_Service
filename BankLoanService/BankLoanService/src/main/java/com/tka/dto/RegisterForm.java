package com.tka.dto;
import jakarta.validation.constraints.*;
public class RegisterForm {
    @NotBlank @Size(max=80)
    private String name;
    @NotBlank @Email @Size(max=120)
    private String email;
    @NotBlank @Pattern(regexp="[0-9]{10}", message="Enter a 10-digit mobile number")
    private String mobile;
    @NotBlank @Pattern(regexp="[a-zA-Z0-9_]{3,40}", message="Use 3–40 letters, digits or underscores")
    private String username;
    @NotBlank @Size(min=8,max=72, message="Password must have 8–72 characters")
    private String password;
    @NotBlank
    private String confirmPassword;


    public RegisterForm() {}
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getConfirmPassword() { return confirmPassword; }
    public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }
}
