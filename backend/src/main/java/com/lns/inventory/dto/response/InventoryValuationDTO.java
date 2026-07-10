package com.lns.inventory.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class InventoryValuationDTO {

    private Long totalProducts;

    private Integer totalQuantity;

    private BigDecimal totalInventoryValue;
}