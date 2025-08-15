package com.example.e_trade_system.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
public class UserResponseDto {
 Long id;
 private String username;
 String email;
 String role;
 String phone;
 String lastName;
 String firstName;
 boolean isActive;

 public UserResponseDto(Long id, String username, String email, String role, String phone, String lastName, String firstName, boolean isActive) {
  this.id = id;
  this.username = username;
  this.email = email;
  this.role = role;
  this.phone = phone;
  this.lastName = lastName;
  this.firstName = firstName;
  this.isActive = isActive;
 }

 public UserResponseDto() {
 }
}
