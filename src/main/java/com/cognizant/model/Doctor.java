package com.cognizant.model;

public class Doctor {
    private String name, specialty, email;

    public Doctor(String name, String specialty, String email) {
        this.name = name;
        this.specialty = specialty;
        this.email = email;
    }

    public String getName() { return name; }
    public String getSpecialty() { return specialty; }
    public String getEmail() { return email; }
}