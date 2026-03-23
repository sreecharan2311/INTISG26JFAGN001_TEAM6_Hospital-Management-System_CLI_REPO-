package com.cognizant.model;

public class Patient {
    private String name, email, username, mobile, gender;

    public Patient(String name, String email, String username, String mobile, String gender) {
        this.name = name;
        this.email = email;
        this.username = username;
        this.mobile = mobile;
        this.gender = gender;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getUsername() { return username; }
    public String getMobile() { return mobile; }
    public String getGender() { return gender; }
}