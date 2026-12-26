package com.infy.handler;


import lombok.Data;


import java.time.LocalDateTime;
@Data
public class ErrorResponse {
    private String status;
    private String message;
    private LocalDateTime timeStamp;
}
