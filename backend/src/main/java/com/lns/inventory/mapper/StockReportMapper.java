package com.lns.inventory.mapper;

import com.lns.inventory.dto.response.StockReportDTO;
import com.lns.inventory.entity.Product;

import java.math.BigDecimal;

public class StockReportMapper {

    private StockReportMapper() {
    }

    public static StockReportDTO toResponseDTO(Product product) {

        return StockReportDTO.builder()
                .productId(product.getId())
                .sku(product.getSku())
                .productName(product.getName())
                .category(product.getCategory().getName())
                .supplier(product.getSupplier().getCompanyName())
                .quantity(product.getQuantity())
                .minStock(product.getMinStock())
                .maxStock(product.getMaxStock())
                .unitPrice(product.getPrice())
                .inventoryValue(
                        product.getPrice()
                                .multiply(BigDecimal.valueOf(product.getQuantity())))
                .build();
    }
}