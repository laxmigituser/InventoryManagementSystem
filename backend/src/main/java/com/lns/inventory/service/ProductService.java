package com.lns.inventory.service;

import com.lns.inventory.dto.ProductRequestDTO;
import com.lns.inventory.dto.ProductResponseDTO;
import com.lns.inventory.entity.Product;
import com.lns.inventory.exception.ProductNotFoundException;
import com.lns.inventory.mapper.ProductMapper;
import com.lns.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import java.math.BigDecimal;
import java.util.List;
import com.lns.inventory.specification.ProductSpecification;
import org.springframework.data.jpa.domain.Specification;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll().stream()
                .map(ProductMapper::toResponseDTO)
                .toList();
    }

    public ProductResponseDTO createProduct(ProductRequestDTO dto) {
        Product product = ProductMapper.toEntity(dto);
        Product savedProduct = productRepository.save(product);
        return ProductMapper.toResponseDTO(savedProduct);
    }

    public ProductResponseDTO  getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        return ProductMapper.toResponseDTO(product);
    }

    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(id));
        existingProduct.setName(dto.getName());
        existingProduct.setDescription(dto.getDescription());
        existingProduct.setPrice(dto.getPrice());
        existingProduct.setQuantity(dto.getQuantity());

        Product updatedProduct = productRepository.save(existingProduct);

        return ProductMapper.toResponseDTO(updatedProduct);
    }

    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(id));
        productRepository.delete(product);
    }

    public Page<ProductResponseDTO> getProducts(
            int page,
            int size,
            String sortBy,
            String direction,
            String keyword,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            Integer minQuantity,
            Integer maxQuantity) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Specification<Product> specification = Specification.unrestricted();
        if (keyword != null && !keyword.isBlank()) {
            specification = specification.and(
                    ProductSpecification.hasName(keyword));
        }
        if (minPrice != null && maxPrice != null) {
            specification = specification.and(
                    ProductSpecification.hasPriceBetween(minPrice, maxPrice));
        }
        if (minQuantity != null) {
            specification = specification.and(
                    ProductSpecification.hasMinimumQuantity(minQuantity));
        }
        if (maxQuantity != null) {
            specification = specification.and(
                    ProductSpecification.hasMaximumQuantity(maxQuantity));
        }
        Page<Product> products = productRepository.findAll(specification, pageable);
        return products.map(ProductMapper::toResponseDTO);
    }
}