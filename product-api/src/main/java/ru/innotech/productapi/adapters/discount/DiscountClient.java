package ru.innotech.productapi.adapters.discount;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import ru.innotech.productapi.adapters.discount.dto.DiscountResponse;

import java.util.List;

@FeignClient(name = "discount-api")
public interface DiscountClient {

    @CircuitBreaker(name = "discountApiCircuitBreaker")
    @Retry(name = "discountApiRetry")
    @Bulkhead(name = "discountBulkhead")
    @GetMapping("/api/v1/discounts")
    List<DiscountResponse> getDiscounts();
}
