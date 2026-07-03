package com.lns.inventory.dto.request;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductSearchRequest {
    private Integer page = 0;
    private Integer size = 10;
    private String sortBy = "id";
    private String direction = "asc";
    private String keyword;
    private BigDecimal minPrice;
    private BigDecimal maxPrice;
    private Integer minQuantity;
    private Integer maxQuantity;
}