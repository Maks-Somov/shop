package ru.vtb.discounttapi.controller;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.ResultMatcher;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import ru.vtb.discountapi.controller.dto.DiscountDto;
import ru.vtb.discountapi.model.DiscountEntity;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

class DiscountControllerTest extends AbstractIntegrationTest {

    private final static String DISCOUNTS_URL = "/api/v1/discounts";

    @Test
    void whenGetDiscountsThenSuccess() throws Exception {
        var discounts = getDiscounts();
        discountRepository.saveAll(discounts);

        var resultMatchers = new ResultMatcher[discounts.size() + 2];
        int i = 0;
        for (;i < discounts.size(); i++) {
            resultMatchers[i] = MockMvcResultMatchers.jsonPath("$.[?(@.productId == " + discounts.get(i).getProductId()
                    + " && @.discount == " +  discounts.get(i).getDiscount() + ")]").exists();
        }
        resultMatchers[i++] = MockMvcResultMatchers.status().isOk();
        resultMatchers[i] = MockMvcResultMatchers.jsonPath("$.length()").value(3);

        mockMvc.perform(
                MockMvcRequestBuilders.get(DISCOUNTS_URL)
                        .contentType(MediaType.APPLICATION_JSON)
        ).andExpectAll(resultMatchers);

        mockMvc.perform(
                MockMvcRequestBuilders.get(DISCOUNTS_URL)
                        .contentType(MediaType.APPLICATION_JSON)
        ).andExpectAll(resultMatchers);

        verify(discountRepository, times(1)).findAll();

    }

    @Test
    void whenPOstDiscountsThenBaRequest() throws Exception {

        String content = objectMapper.writeValueAsString(List.of(
                new DiscountDto(1L, BigDecimal.valueOf(0.01)),
                new DiscountDto(1L, BigDecimal.valueOf(0.05))
        ));

        mockMvc.perform(
                MockMvcRequestBuilders.post(DISCOUNTS_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(content)
        ).andExpect(MockMvcResultMatchers.status().isBadRequest());
    }

    @Test
    void whenPOstDiscountsThenSuccess() throws Exception {

        var discounts = getDiscounts();

        String content = objectMapper.writeValueAsString(
                discounts.stream().map(discountMapper::toDto).toList());

        mockMvc.perform(
                MockMvcRequestBuilders.post(DISCOUNTS_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(content)
        ).andExpect(MockMvcResultMatchers.status().isOk());

        var actual = discountRepository.findAll();

        assertEquals(discounts.size(), actual.size());
        assertTrue(actual.stream().anyMatch(discounts::contains));
    }

    private static List<DiscountEntity> getDiscounts() {
        return List.of(
                new DiscountEntity(1L,BigDecimal.valueOf(0.05)),
                new DiscountEntity(2L,BigDecimal.valueOf(0.10)),
                new DiscountEntity(3L,BigDecimal.valueOf(0.15))
        );
    }

}
