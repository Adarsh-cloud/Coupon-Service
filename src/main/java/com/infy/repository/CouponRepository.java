package com.infy.repository;

import com.infy.DTO.CouponInfo;

import java.util.HashMap;
import java.util.Map;

public interface CouponRepository {

    CouponInfo findByCode(String code);

}
