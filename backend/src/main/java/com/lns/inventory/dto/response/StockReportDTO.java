package com.lns.inventory.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class StockReportDTO {

    private Long productId;

    private String sku;

    private String productName;

    private String category;

    private String supplier;

    private Integer quantity;

    private Integer minStock;

    private Integer maxStock;

    private BigDecimal unitPrice;

    private BigDecimal inventoryValue;
}