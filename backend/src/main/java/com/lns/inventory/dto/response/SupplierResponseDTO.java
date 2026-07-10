package com.lns.inventory.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SupplierResponseDTO {

    private Long id;

    private String supplierCode;
    private String companyName;
    private String contactPerson;
    private String email;
    private String phone;
    private String address;
    private String city;

    private String state;

    private String country;

    private String postalCode;

    private Boolean status;
}