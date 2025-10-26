package ru.vtb.discountapi.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.vtb.discountapi.controller.dto.DiscountDto;
import ru.vtb.discountapi.mapper.DiscountMapper;
import ru.vtb.discountapi.repository.DiscountRepository;
import ru.vtb.discountapi.service.DiscountService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DiscountServiceImpl implements DiscountService {

    private final DiscountMapper mapper;
    private final DiscountRepository repository;

    public final static String CACHE_NAME = "discounts";

    @Transactional
    @CacheEvict(CACHE_NAME)
    @Override
    public void postDiscounts(List<DiscountDto> discounts) {
        repository.saveAll(
                discounts.stream().map(mapper::toEntity).toList()
        );
    }

    @Transactional(readOnly = true)
    @Cacheable(CACHE_NAME)
    @Override
    public List<DiscountDto> getDiscounts() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

}
