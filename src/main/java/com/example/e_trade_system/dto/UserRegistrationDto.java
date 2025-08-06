package com.example.e_trade_system.dto;

import jakarta.validation.constraints.NotBlank;

public class UserRegistrationDto {
    @NotBlank(message = "cant be empty")
    private String username;
    @NotBlank(message = "cant be empty")
    private String password;
    @NotBlank(message = "cant be empty")
    private String firstName;
    @NotBlank(message = "cant be empty")
    private String lastName;
    @NotBlank(message = "cant be empty")
    private String email;
    private String phone;

    public UserRegistrationDto(String username, String password, String firstName, String lastName, String email, String phone) {
        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
    }

    public UserRegistrationDto() {}

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }
}
