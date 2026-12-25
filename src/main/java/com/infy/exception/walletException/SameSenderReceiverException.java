package com.infy.exception.walletException;

public class SameSenderReceiverException extends RuntimeException{
    public SameSenderReceiverException(String message) {
        super(message);
    }
}
