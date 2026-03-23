package com.cognizant.model;

public class Notification {
    private String type, message;

    public Notification(String type, String message) {
        this.type = type;
        this.message = message;
    }

    public String getType() { return type; }
    public String getMessage() { return message; }

}
