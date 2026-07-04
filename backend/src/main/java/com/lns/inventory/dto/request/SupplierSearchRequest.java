package com.lns.inventory.dto.request;

import lombok.Data;

@Data
public class SupplierSearchRequest {
    private String companyName;
    private String city;
    private Boolean status;
    private int page = 0;
    private int size = 10;
    private String sortBy = "companyName";
    private String direction = "asc";
}
