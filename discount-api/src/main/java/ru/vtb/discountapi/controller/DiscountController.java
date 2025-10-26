package ru.vtb.discountapi.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.vtb.discountapi.controller.dto.DiscountDto;
import ru.vtb.discountapi.exception.DuplicatesException;
import ru.vtb.discountapi.mapper.DiscountMapper;
import ru.vtb.discountapi.repository.DiscountRepository;
import ru.vtb.discountapi.service.DiscountService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/discounts")
@AllArgsConstructor
public class DiscountController {

    private final DiscountService service;
    private final DiscountMapper mapper;
    private final DiscountRepository repository;

    @GetMapping
    public ResponseEntity<List<DiscountDto>> getDiscounts() {
        return ResponseEntity.ok(
                service.getDiscounts()
        );
    }

    @PostMapping
    public ResponseEntity<Void> postDiscounts(
            @RequestBody
            List<DiscountDto> discounts) {

        check(discounts);

        service.postDiscounts(discounts);

        return ResponseEntity.ok().build();
    }

    private void check(List<DiscountDto> discounts) {

        var map = new HashMap<Long, Integer>();

        discounts.forEach(it ->
            map.put(it.productId(), map.getOrDefault(it.productId(), 0) + 1)
        );

        var duplicates = map.entrySet().stream().filter(it -> it.getValue() > 1)
                .map(Map.Entry::getKey).map(Object::toString).toList();

        if (!duplicates.isEmpty())
            throw new DuplicatesException("Duplicates product ids:" + String.join(",", duplicates));
    }
}
