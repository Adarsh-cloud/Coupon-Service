package com.infy;



import com.infy.DTO.CouponInfo;
import com.infy.DTO.CouponRequestDTO;
import com.infy.DTO.CouponResponseDTO;
import com.infy.exception.CouponExpiredException;
import com.infy.exception.CouponNotFoundException;
import com.infy.exception.MinimumOrderValueException;
import com.infy.repository.CouponRepository;
import com.infy.service.CouponServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CouponServiceImplTest {

    @Mock
    private CouponRepository couponRepository;

    @InjectMocks
    private CouponServiceImpl couponService;

    @Test
    void applyCoupon_validWelcome50_returnsDiscountedResponse() {
        CouponRequestDTO request = new CouponRequestDTO();
        request.setCouponCode("WELCOME50");
        request.setCartAmount(300.0);

        when(couponRepository.findByCode("WELCOME50"))
                .thenReturn(new CouponInfo(50, 200, false));

        CouponResponseDTO response = couponService.applyCoupon(request);

        assertEquals("WELCOME50", response.getCouponCode());
        assertEquals(300.0, response.getOriginalAmount());
        assertEquals(150.0, response.getDiscountApplied());
        assertEquals(150.0, response.getFinalAmount());
        assertEquals("Coupon applied successfully", response.getMessage());
        verify(couponRepository).findByCode("WELCOME50");
    }

    @Test
    void applyCoupon_exactMinimumOrderValue_appliesDiscount() {
        CouponRequestDTO request = new CouponRequestDTO();
        request.setCouponCode("FLAT100");
        request.setCartAmount(500.0);

        when(couponRepository.findByCode("FLAT100"))
                .thenReturn(new CouponInfo(10, 500, false));

        CouponResponseDTO response = couponService.applyCoupon(request);

        assertEquals(50.0, response.getDiscountApplied());
        assertEquals(450.0, response.getFinalAmount());
        assertEquals("Coupon applied successfully", response.getMessage());
    }

    @Test
    void applyCoupon_belowMinimumOrderValue_throwsMinimumOrderValueException() {
        CouponRequestDTO request = new CouponRequestDTO();
        request.setCouponCode("WELCOME50");
        request.setCartAmount(100.0);

        when(couponRepository.findByCode("WELCOME50"))
                .thenReturn(new CouponInfo(50, 200, false));

        MinimumOrderValueException ex = assertThrows(
                MinimumOrderValueException.class,
                () -> couponService.applyCoupon(request)
        );
        assertEquals("cart value is lower then coupon min value", ex.getMessage());
    }

    @Test
    void applyCoupon_expiredCoupon_throwsCouponExpiredException() {
        CouponRequestDTO request = new CouponRequestDTO();
        request.setCouponCode("OLD2024");
        request.setCartAmount(500.0);

        when(couponRepository.findByCode("OLD2024"))
                .thenReturn(new CouponInfo(30, 100, true));

        CouponExpiredException ex = assertThrows(
                CouponExpiredException.class,
                () -> couponService.applyCoupon(request)
        );
        assertEquals("Coupon is expired", ex.getMessage());
    }

    @Test
    void applyCoupon_couponNotFound_throwsCouponNotFoundException() {
        CouponRequestDTO request = new CouponRequestDTO();
        request.setCouponCode("INVALID");
        request.setCartAmount(500.0);

        when(couponRepository.findByCode("INVALID"))
                .thenThrow(new CouponNotFoundException("Coupon with code INVALID not found"));

        CouponNotFoundException ex = assertThrows(
                CouponNotFoundException.class,
                () -> couponService.applyCoupon(request)
        );
        assertEquals("Coupon with code INVALID not found", ex.getMessage());
    }
}
