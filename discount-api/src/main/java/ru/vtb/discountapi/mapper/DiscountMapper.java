package ru.vtb.discountapi.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import ru.vtb.discountapi.controller.dto.DiscountDto;
import ru.vtb.discountapi.model.DiscountEntity;

import java.math.BigDecimal;

@Mapper(componentModel = "spring",
        uses = {},
        imports = {BigDecimal.class},
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DiscountMapper {
    DiscountDto toDto(DiscountEntity product);

    DiscountEntity toEntity(DiscountDto productRequest);
}
