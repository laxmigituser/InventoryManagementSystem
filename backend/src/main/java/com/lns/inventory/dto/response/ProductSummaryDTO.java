

package com.lns.inventory.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class ProductSummaryDTO {

    private Long id;

    private String name;

    private String sku;

    private BigDecimal price;

    private Integer quantity;
}
