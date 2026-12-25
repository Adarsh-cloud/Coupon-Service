package com.infy.exception.walletException;

public class InvalidATransferAmountException extends RuntimeException{
    public InvalidATransferAmountException(String message) {
        super(message);
    }
}
