package com.eventostec.api.service;

import com.eventostec.api.domain.coupon.Coupon;
import com.eventostec.api.domain.coupon.CouponRequestDTO;
import com.eventostec.api.domain.event.Event;
import com.eventostec.api.repositories.CouponRepository;
import com.eventostec.api.repositories.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class CouponService {
    @Autowired
    private CouponRepository couponRepository;
    @Autowired
    private EventRepository eventRepository;

    public Coupon addCouponToEvent(UUID eventId, CouponRequestDTO data){
         Event event = eventRepository.findById(eventId).orElseThrow(()-> new IllegalArgumentException("Event Not found"));
         Coupon newCoupon = new Coupon();
         newCoupon.setCode(data.code());
         newCoupon.setDiscount(data.discount());
         newCoupon.setValid(new Date(String.valueOf(data.valid())));
         newCoupon.setEvent(event);


        couponRepository.save(newCoupon);
         return newCoupon;
    }
    public List<Coupon> consultCoupons(UUID eventid ,Date date){
        List<Coupon> coupons = couponRepository.findByEventIdAndValidAfter(eventid, date);
        return coupons;
    }
}
