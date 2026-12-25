package com.infy.service;

import com.infy.DTO.CouponInfo;
import com.infy.DTO.CouponRequestDTO;
import com.infy.DTO.CouponResponseDTO;
import com.infy.exception.CouponExpiredException;
import com.infy.exception.CouponNotFoundException;
import com.infy.exception.MinimumOrderValueException;
import com.infy.repository.CouponRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class CouponServiceImpl implements CouponService {
    private CouponRepository couponRepository;

   @Autowired
    public CouponServiceImpl(CouponRepository couponRepository) {
        this.couponRepository = couponRepository;
    }

    @Override
    public CouponResponseDTO applyCoupon(CouponRequestDTO couponRequestDTO) {
        log.info("Coupon Code :: {} ",couponRequestDTO.getCouponCode() +"cart value :: "+couponRequestDTO.getCartAmount());
        CouponResponseDTO couponResponseDTO = new CouponResponseDTO();
        try {
            CouponInfo couponInfo = couponRepository.findByCode(couponRequestDTO.getCouponCode());
            if(couponInfo!=null){
                if(couponInfo.isExpired()){
                    log.warn("Coupon is expired");
                    throw new CouponExpiredException("Coupon is expired");
                }
                if(couponRequestDTO.getCartAmount()<couponInfo.minOrderAmount()){
                    log.warn("cart value is lower then coupon min value");
                    throw new MinimumOrderValueException("cart value is lower then coupon min value");
                }
                double discountAmount = couponRequestDTO.getCartAmount() * (couponInfo.discountPercent() / 100.0);
                double discountedPrice = couponRequestDTO.getCartAmount() - discountAmount;
                log.info("discounted price {}",discountedPrice);

                couponResponseDTO.setCouponCode(couponRequestDTO.getCouponCode());
                couponResponseDTO.setDiscountApplied(discountAmount);
                couponResponseDTO.setFinalAmount(discountedPrice);
                couponResponseDTO.setOriginalAmount(couponRequestDTO.getCartAmount());
                couponResponseDTO.setMessage("Coupon applied successfully");
                return  couponResponseDTO;
            }
        }
        catch (CouponNotFoundException ex){
            log.warn("Coupon not found");
            throw ex;
        }
        return couponResponseDTO;
    }
}
