package com.cognizant.model;

public class Pharmacy {
    private int patientId;
    private String prescription;

    public Pharmacy(int patientId, String prescription) {
        this.patientId = patientId;
        this.prescription = prescription;
    }

    public int getPatientId() { return patientId; }
    public String getPrescription() { return prescription; }

}
