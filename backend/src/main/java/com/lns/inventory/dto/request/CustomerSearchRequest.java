package com.lns.inventory.dto.request;

import lombok.Data;

@Data
public class CustomerSearchRequest {
    private String customerName;
    private String email;
    private String city;
    private Boolean status;
    private int page = 0;
    private int size = 10;
    private String sortBy = "customerName";
    private String direction = "asc";
}
