package com.lns.inventory.mapper;

import com.lns.inventory.dto.request.CategoryRequestDTO;
import com.lns.inventory.dto.response.CategoryResponseDTO;
import com.lns.inventory.entity.Category;

public class CategoryMapper {
    private CategoryMapper() {
    }

    public static Category toEntity(CategoryRequestDTO dto) {
        return Category.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .build();
    }

    public static CategoryResponseDTO toResponseDTO(Category category) {
        return CategoryResponseDTO.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .build();
    }

}