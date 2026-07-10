package com.lns.inventory.dto.response;

import com.lns.inventory.entity.enums.ProductStatus;
import lombok.Data;

import java.math.BigDecimal;
@Data
public class ProductResponseDTO {

        private Long id;
        private String name;
        private String description;
        private BigDecimal price;
        private Integer quantity;
        private String sku;
        private String barcode;
        private String imageUrl;
        private Integer minStock;
        private Integer maxStock;
        private ProductStatus status;
        private CategorySummaryDTO category;
        private SupplierSummaryDTO supplier;
}