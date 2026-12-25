package com.infy.DTO;

import lombok.Data;

@Data
public class CouponResponseDTO {
    private String couponCode;
    private Double originalAmount;
    private Double discountApplied;
    private Double finalAmount;
    private String message;
}
