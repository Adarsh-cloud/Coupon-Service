package com.infy.handler;

import com.infy.DTO.walletDTO.AccountResponseDTO;
import com.infy.exception.walletException.AccountNotFoundException;
import com.infy.exception.walletException.InsufficientBalanceException;
import com.infy.exception.walletException.InvalidATransferAmountException;
import com.infy.exception.walletException.SameSenderReceiverException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class WalletHandler {

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<ErrorResponse> accountNotFoundHandler(AccountNotFoundException exception){
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setStatus("FAILED");
        errorResponse.setMessage(exception.getMessage());
        errorResponse.setTimeStamp(LocalDateTime.now());
       return new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler({SameSenderReceiverException.class, InvalidATransferAmountException.class ,InsufficientBalanceException.class})
    public ResponseEntity<ErrorResponse> secondTypeExceptionHandler(RuntimeException ex){
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setStatus("FAILED");
        errorResponse.setMessage(ex.getMessage());
        errorResponse.setTimeStamp(LocalDateTime.now());
        return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> genericException(Exception ex){
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setStatus("FAILED");
        errorResponse.setMessage(ex.getMessage());
        errorResponse.setTimeStamp(LocalDateTime.now());
        return new ResponseEntity<>(errorResponse,HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
