package com.lns.inventory.mapper;

import com.lns.inventory.dto.request.ProductRequestDTO;
import com.lns.inventory.dto.response.ProductResponseDTO;
import com.lns.inventory.dto.response.SupplierSummaryDTO;
import com.lns.inventory.entity.Product;
import com.lns.inventory.dto.response.CategorySummaryDTO;
import com.lns.inventory.entity.Category;
import com.lns.inventory.entity.Supplier;

public class ProductMapper {

    public static Product toEntity(ProductRequestDTO dto, Category category, Supplier supplier) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());
        product.setCategory(category);
        product.setSupplier(supplier);
        return product;
    }

    public static ProductResponseDTO toResponseDTO(Product product) {
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setQuantity(product.getQuantity());
        if (product.getCategory() != null) {
            dto.setCategory(CategorySummaryDTO.builder()
                            .id(product.getCategory().getId())
                            .name(product.getCategory().getName())
                            .build());
        }
        if (product.getSupplier() != null) {
            dto.setSupplier(
                    SupplierSummaryDTO.builder()
                            .id(product.getSupplier().getId())
                            .companyName(product.getSupplier().getCompanyName())
                            .build()
            );
        }
        return dto;
    }
}