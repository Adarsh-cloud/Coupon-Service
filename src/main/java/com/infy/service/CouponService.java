package com.infy.service;

import com.infy.DTO.CouponRequestDTO;
import com.infy.DTO.CouponResponseDTO;

public interface CouponService {
    CouponResponseDTO applyCoupon(CouponRequestDTO couponRequestDTO);
}
