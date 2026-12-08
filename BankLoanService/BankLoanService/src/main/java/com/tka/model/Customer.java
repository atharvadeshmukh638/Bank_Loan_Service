package com.tka.model;

import jakarta.persistence.*;

@Entity
@Table(name="customers")
public class Customer {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, length=80)
    private String name;
    @Column(nullable=false, unique=true, length=120)
    private String email;
    @Column(nullable=false, length=15)
    private String mobile;
    @Column(nullable=false, unique=true, length=40)
    private String username;
    @Column(nullable=false, length=100)
    private String password;
    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=15)
    private Role role = Role.CUSTOMER;


    public Customer() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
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
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
}
