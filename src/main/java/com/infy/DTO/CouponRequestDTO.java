package com.infy.DTO;

import lombok.Data;

@Data
public class CouponRequestDTO {
    private String couponCode;
    private Double cartAmount;
}
