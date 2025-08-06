package com.example.e_trade_system.dto;


public class AvailabilityResponse {
    private Boolean usernameAvailable;
    private Boolean emailAvailable;

    public Boolean getUsernameAvailable() { return usernameAvailable; }
    public void setUsernameAvailable(Boolean usernameAvailable) { this.usernameAvailable = usernameAvailable; }

    public Boolean getEmailAvailable() { return emailAvailable; }
    public void setEmailAvailable(Boolean emailAvailable) { this.emailAvailable = emailAvailable; }
}
