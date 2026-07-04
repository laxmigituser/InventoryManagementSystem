package com.lns.inventory.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DashboardResponseDTO {

    private long totalProducts;

    private long totalCategories;

    private long totalSuppliers;

    private long lowStockProducts;
}