package com.infy.repository;

import com.infy.DTO.CouponInfo;
import com.infy.exception.CouponNotFoundException;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
@Slf4j
public class CouponRepositoryImpl implements CouponRepository{
   private static final Map<String, CouponInfo> map= new HashMap<>(
           Map.of("WELCOME50",new CouponInfo(50,200,false),
           "FLAT100",new CouponInfo(10,500,false),
           "OLD2024",new CouponInfo(30,100,true)));


    @Override
    public CouponInfo findByCode(String code) {
        log.info("Finding coupon by code {} ",code);
        if(map.containsKey(code)){
            return map.get(code);
        }
        else{
            log.warn("Coupon with code {} not found",code);
            throw new CouponNotFoundException("Coupon with code "+code+" not found");
        }
    }
}
