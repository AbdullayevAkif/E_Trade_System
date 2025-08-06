package com.example.e_trade_system.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
public class UserResponseDto {
 Long id;
   private String username;
    String password;
    String email;
    String role;
    String phone;
    String lastName;
    String firstName;
    boolean isActive;

 public UserResponseDto(String username, String password, String email, String role, String phone, String lastName, String firstName, boolean isActive) {
  this.username = username;
  this.password = password;
  this.email = email;
  this.role = role;
  this.phone = phone;
  this.lastName = lastName;
  this.firstName = firstName;
  this.isActive = isActive;
 }

 public UserResponseDto() {}

}
