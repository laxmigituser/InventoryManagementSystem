package com.lns.inventory.dto.response;

import lombok.Data;

import java.math.BigDecimal;
@Data
public class ProductResponseDTO {

        private Long id;
        private String name;
        private String description;
        private BigDecimal price;
        private Integer quantity;
        private CategorySummaryDTO category;
        private SupplierSummaryDTO supplier;
}