package ru.vtb.discountapi.service;

import org.springframework.transaction.annotation.Transactional;
import ru.vtb.discountapi.controller.dto.DiscountDto;
import ru.vtb.discountapi.model.DiscountEntity;

import java.util.List;

public interface DiscountService {
    @Transactional
    void postDiscounts(List<DiscountDto> discounts);

    @Transactional(readOnly = true)
    List<DiscountDto> getDiscounts();
}
