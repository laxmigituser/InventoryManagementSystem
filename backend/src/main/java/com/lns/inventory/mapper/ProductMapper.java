package com.lns.inventory.mapper;

import com.lns.inventory.dto.request.ProductRequestDTO;
import com.lns.inventory.dto.response.ProductResponseDTO;
import com.lns.inventory.entity.Product;
import com.lns.inventory.dto.response.CategorySummaryDTO;
import com.lns.inventory.entity.Category;

public class ProductMapper {

    public static Product toEntity(ProductRequestDTO dto, Category category) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());
        product.setCategory(category);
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
        return dto;
    }
}