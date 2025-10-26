package ru.vtb.discountapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.vtb.discountapi.model.DiscountEntity;

public interface DiscountRepository extends JpaRepository<DiscountEntity, Long> {
}
