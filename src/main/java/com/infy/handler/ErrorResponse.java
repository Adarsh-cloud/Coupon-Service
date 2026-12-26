package com.infy.handler;

import com.infy.DTO.walletDTO.AccountResponseDTO;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
@Data
public class ErrorResponse {
    private String status;
    private String message;
    private LocalDateTime timeStamp;
}
