package com.lns.inventory.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CategoryReportDTO {

    private Long categoryId;

    private String categoryName;

    private Long totalProducts;

    private Integer totalQuantity;
}