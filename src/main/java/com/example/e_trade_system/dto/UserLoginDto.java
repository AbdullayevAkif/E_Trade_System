package com.example.e_trade_system.dto;

import jakarta.validation.constraints.NotBlank;

public class UserLoginDto {
    @NotBlank(message = "cant be empty")
    private String usernameOrEmail;
    @NotBlank(message = "cant be empty")
    private String password;

    public UserLoginDto(String usernameOrEmail, String password) {
        this.usernameOrEmail = usernameOrEmail;
        this.password = password;
    }
    public UserLoginDto() {}

    public String getUsernameOrEmail() {
        return usernameOrEmail;
    }

    public void setUsernameOrEmail(String usernameOrEmail) {
        this.usernameOrEmail = usernameOrEmail;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }


}
