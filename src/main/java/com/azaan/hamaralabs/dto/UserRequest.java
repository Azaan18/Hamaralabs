package com.azaan.hamaralabs.dto;

public class UserRequest {

    private String name;
    private String rollNo;
    private String school;
    private String email;
    private String password;

    public UserRequest() {
    }

    public UserRequest(String name, String rollNo, String school,
                       String email, String password) {
        this.name = name;
        this.rollNo = rollNo;
        this.school = school;
        this.email = email;
        this.password = password;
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}