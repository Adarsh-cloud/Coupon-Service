package com.infy.controller;

import com.infy.DTO.CouponRequestDTO;
import com.infy.DTO.CouponResponseDTO;
import com.infy.exception.CouponExpiredException;
import com.infy.exception.CouponNotFoundException;
import com.infy.exception.MinimumOrderValueException;
import com.infy.service.CouponService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CouponController {

    private CouponService couponService;

    @Autowired
    public CouponController(CouponService couponService) {
        this.couponService = couponService;
    }

    @PostMapping("/coupon")
    public ResponseEntity<CouponResponseDTO> couponDetails(@RequestBody CouponRequestDTO couponRequestDTO){
        CouponResponseDTO couponResponseDTO=new CouponResponseDTO();
        couponResponseDTO.setOriginalAmount(couponRequestDTO.getCartAmount());
        couponResponseDTO.setCouponCode(couponRequestDTO.getCouponCode());
        couponResponseDTO.setDiscountApplied(0.0);
        couponResponseDTO.setFinalAmount(0.0);
        try{
             couponResponseDTO = couponService.applyCoupon(couponRequestDTO);
        } catch (CouponNotFoundException ex) {
            couponResponseDTO.setMessage(ex.getMessage());
            return new ResponseEntity<>(couponResponseDTO, HttpStatus.NOT_FOUND);
        }
        catch (CouponExpiredException| MinimumOrderValueException ex){
            couponResponseDTO.setMessage(ex.getMessage());
            return  new ResponseEntity<>(couponResponseDTO,HttpStatus.BAD_REQUEST);
        }
        catch(Exception ex){
            couponResponseDTO.setMessage(ex.getMessage());
            return new ResponseEntity<>(couponResponseDTO,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>(couponResponseDTO,HttpStatus.OK);
    }


}
