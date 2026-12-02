package com.example.login.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false, length = 150)
    private String collegeName;

    @Column(nullable = false, length = 100)
    private String password;

    protected User() {}

    public User(String name, String email, String collegeName, String password) {
        this.name = name;
        this.email = email;
        this.collegeName = collegeName;
        this.password = password;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getCollegeName() { return collegeName; }
    public String getPassword() { return password; }
}
