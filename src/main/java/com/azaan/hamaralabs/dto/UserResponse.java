package com.azaan.hamaralabs.dto;

import com.azaan.hamaralabs.entity.Role;

public class UserResponse {

    private Long id;
    private String name;
    private String rollNo;
    private String school;
    private String email;
    private Role role;

    public UserResponse() {
    }

    public UserResponse(Long id, String name, String rollNo,
                        String school, String email, Role role) {
        this.id = id;
        this.name = name;
        this.rollNo = rollNo;
        this.school = school;
        this.email = email;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}