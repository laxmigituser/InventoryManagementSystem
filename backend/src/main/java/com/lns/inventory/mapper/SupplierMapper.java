package com.lns.inventory.mapper;

import com.lns.inventory.dto.request.SupplierRequestDTO;
import com.lns.inventory.dto.response.SupplierResponseDTO;
import com.lns.inventory.entity.Supplier;

public class SupplierMapper {

    public static Supplier toEntity(SupplierRequestDTO dto) {
        Supplier supplier = new Supplier();
        supplier.setSupplierCode(dto.getSupplierCode());
        supplier.setCompanyName(dto.getCompanyName());
        supplier.setContactPerson(dto.getContactPerson());
        supplier.setEmail(dto.getEmail());
        supplier.setPhone(dto.getPhone());
        supplier.setAddress(dto.getAddress());
        supplier.setCity(dto.getCity());
        supplier.setState(dto.getState());
        supplier.setCountry(dto.getCountry());
        supplier.setPostalCode(dto.getPostalCode());
        supplier.setStatus(dto.getStatus());
        return supplier;
    }

    public static SupplierResponseDTO toResponseDTO(Supplier supplier) {
        return SupplierResponseDTO.builder()
                .id(supplier.getId())
                .supplierCode(supplier.getSupplierCode())
                .companyName(supplier.getCompanyName())
                .contactPerson(supplier.getContactPerson())
                .email(supplier.getEmail())
                .phone(supplier.getPhone())
                .address(supplier.getAddress())
                .city(supplier.getCity())
                .state(supplier.getState())
                .country(supplier.getCountry())
                .postalCode(supplier.getPostalCode())
                .status(supplier.getStatus())
                .build();
    }
}