package com.lns.inventory.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
public class DashboardResponseDTO {
    private Long totalProducts;
    private Long activeProducts;
    private Long inactiveProducts;
    private Long lowStockProducts;
    private Long outOfStockProducts;
    private Long totalCategories;
    private Long totalSuppliers;
    private Long totalCustomers;
    private BigDecimal inventoryValue;
    private List<ProductSummaryDTO> topProducts;
}