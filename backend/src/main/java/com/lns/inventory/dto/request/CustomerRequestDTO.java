package com.lns.inventory.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CustomerRequestDTO {
    @NotBlank(message = "Customer name is required")
    private String customerName;
    @Email(message = "Invalid email")
    private String email;
    @NotBlank(message = "Phone is required")
    private String phone;
    private String address;
    private String city;
    private String state;
    private String country;
    private String postalCode;
    private Boolean status = true;
}