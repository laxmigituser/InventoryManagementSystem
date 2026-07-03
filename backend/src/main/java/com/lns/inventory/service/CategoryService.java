package com.lns.inventory.service;

import com.lns.inventory.dto.request.CategoryRequestDTO;
import com.lns.inventory.dto.response.CategoryResponseDTO;
import com.lns.inventory.entity.Category;
import com.lns.inventory.exception.CategoryNotFoundException;
import com.lns.inventory.exception.DuplicateCategoryException;
import com.lns.inventory.mapper.CategoryMapper;
import com.lns.inventory.repository.CategoryRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryResponseDTO create(CategoryRequestDTO dto) {
        categoryRepository.findByNameIgnoreCase(dto.getName())
                .ifPresent(category -> {throw new DuplicateCategoryException("Category already exists");});
        Category category = CategoryMapper.toEntity(dto);
        category = categoryRepository.save(category);
        return CategoryMapper.toResponseDTO(category);
    }

    public List<CategoryResponseDTO> getAll() {
        return categoryRepository.findAll()
                .stream()
                .map(CategoryMapper::toResponseDTO)
                .toList();
    }

    public CategoryResponseDTO getById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new CategoryNotFoundException(id));
        return CategoryMapper.toResponseDTO(category);
    }

    public CategoryResponseDTO update(Long id, CategoryRequestDTO dto) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        category = categoryRepository.save(category);
        return CategoryMapper.toResponseDTO(category);
    }

    public void delete(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
        categoryRepository.delete(category);
    }



}
