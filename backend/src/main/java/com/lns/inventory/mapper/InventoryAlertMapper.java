package com.lns.inventory.mapper;

import com.lns.inventory.dto.response.InventoryAlertResponseDTO;
import com.lns.inventory.entity.Product;

public class InventoryAlertMapper {

    private InventoryAlertMapper() {
    }

    public static InventoryAlertResponseDTO toResponseDTO(
            Product product,
            String alertType) {

        return InventoryAlertResponseDTO.builder()
                .productId(product.getId())
                .productName(product.getName())
                .sku(product.getSku())
                .quantity(product.getQuantity())
                .minStock(product.getMinStock())
                .maxStock(product.getMaxStock())
                .alertType(alertType)
                .build();
    }
}