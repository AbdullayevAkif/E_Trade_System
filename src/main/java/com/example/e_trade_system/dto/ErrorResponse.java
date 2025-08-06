package com.example.e_trade_system.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ErrorResponse {

    String Code;
    String message;
    long timestamp;


    public ErrorResponse(String code, String message, long timestamp) {
        Code = code;
        this.message = message;
        this.timestamp = timestamp;
    }

}
