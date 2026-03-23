package com.cognizant.model;

public class Billing {
    private int patientId;
    private double amount;
    private String status;

    public Billing(int patientId, double amount, String status) {
        this.patientId = patientId;
        this.amount = amount;
        this.status = status;
    }

    public int getPatientId() { return patientId; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }
}
