package ru.vtb.discountapi.controller.dto;

import org.springframework.lang.NonNull;

import java.math.BigDecimal;

public record DiscountDto(
        @NonNull Long productId,
        @NonNull BigDecimal discount
) {
}
