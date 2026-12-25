package com.infy.exception;

public class CouponExpiredException extends RuntimeException{
    public CouponExpiredException(String message) {
        super(message);
    }
}
