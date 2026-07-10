package com.lns.inventory.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SupplierReportDTO {

    private Long supplierId;

    private String supplierName;

    private Long totalProducts;

    private Integer totalQuantity;
}