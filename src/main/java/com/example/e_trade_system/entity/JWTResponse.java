package com.example.e_trade_system.entity;

import com.example.e_trade_system.dto.UserResponseDto;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class JWTResponse {

    String token;
    String type = "Bearer";
    UserResponseDto dto;

    public JWTResponse(UserResponseDto dto, String type, String token) {
        this.dto = dto;
        this.type = type;
        this.token = token;
    }


    public JWTResponse(UserResponseDto dto, String token) {
        this.dto = dto;
        this.token = token;
    }


    public JWTResponse() {}

}
