package com.lns.inventory.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class InventoryAlertResponseDTO {

    private Long productId;

    private String productName;

    private String sku;

    private Integer quantity;

    private Integer minStock;

    private Integer maxStock;

    private String alertType;
}