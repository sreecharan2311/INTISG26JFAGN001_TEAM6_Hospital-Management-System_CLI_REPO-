package com.cognizant.model;

public class Appointment {
    private int patientId;
    private int doctorId;
    private String date;

    //  Constructor name must match the class name
    public Appointment(int patientId, int doctorId, String date) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
    }

    // Getters
    public int getPatientId() { return patientId; }
    public int getDoctorId() { return doctorId; }
    public String getDate() { return date; }
}