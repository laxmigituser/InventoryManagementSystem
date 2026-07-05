package com.lns.inventory.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CategoryStatisticsDTO {

    private String categoryName;

    private Long totalProducts;
}