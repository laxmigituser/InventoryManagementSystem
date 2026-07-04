package com.lns.inventory.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CategorySummaryDTO {

    private Long id;
    private String name;
}