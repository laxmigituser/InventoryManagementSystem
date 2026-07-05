package com.lns.inventory.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SupplierStatisticsDTO {

    private String supplierName;

    private Long totalProducts;
}
