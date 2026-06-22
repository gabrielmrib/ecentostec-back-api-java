package com.eventostec.api.domain.event;

import java.util.Date;
import java.util.List;
import java.util.UUID;

public record EventDetailsDTO(
        UUID id,
        String title,
        String description,
        Date date,
        String city,
        String State,
        String imgUrl,
        String eventUrl,
        List<EventDetailsDTO.CouponDTO> coupons // <-- Aponta para o record interno abaixo
) {

    // O Record interno mora aqui dentro das chaves do record principal!
    // Ele já é implicitamente 'public static' por ser um record aninhado.
    public record CouponDTO(
            String code,
            Integer discount,
            Date valid
    ) {}
}