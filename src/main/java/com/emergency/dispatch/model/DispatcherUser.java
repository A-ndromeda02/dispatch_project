package com.emergency.dispatch.model;

import javax.persistence.*;

@Entity
public class DispatcherUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String role;

    private String phone;

    // Default constructor
    public DispatcherUser() {}

    // Constructor with fields
    public DispatcherUser(String name, String role, String phone) {
        this.name = name;
        this.role = role;
        this.phone = phone;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
