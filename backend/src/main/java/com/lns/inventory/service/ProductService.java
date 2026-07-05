package com.lns.inventory.service;

import com.lns.inventory.dto.request.ProductRequestDTO;
import com.lns.inventory.dto.response.ProductResponseDTO;
import com.lns.inventory.dto.request.ProductSearchRequest;
import com.lns.inventory.entity.Category;
import com.lns.inventory.entity.Product;
import com.lns.inventory.entity.Supplier;
import com.lns.inventory.exception.*;
import com.lns.inventory.mapper.ProductMapper;
import com.lns.inventory.repository.CategoryRepository;
import com.lns.inventory.repository.ProductRepository;
import com.lns.inventory.repository.SupplierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;
import com.lns.inventory.specification.ProductSpecification;
import org.springframework.data.jpa.domain.Specification;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final SupplierRepository supplierRepository;

//    public ProductService(ProductRepository productRepository) {
//        this.productRepository = productRepository;
//    }

    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll().stream()
                .map(ProductMapper::toResponseDTO)
                .toList();
    }

    public ProductResponseDTO createProduct(ProductRequestDTO dto) {
        if (productRepository.existsBySku(dto.getSku())) {
            throw new DuplicateSkuException(dto.getSku());
        }
        if (dto.getBarcode() != null
                && !dto.getBarcode().isBlank()
                && productRepository.existsByBarcode(dto.getBarcode())) {
            throw new DuplicateBarcodeException(dto.getBarcode());
        }
        Category category = categoryRepository
                .findById(dto.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException(dto.getCategoryId()));
        Supplier supplier = supplierRepository.findById(dto.getSupplierId())
                .orElseThrow(() -> new SupplierNotFoundException(dto.getSupplierId()));
        Product product = ProductMapper.toEntity(dto, category, supplier);
        product = productRepository.save(product);
        return ProductMapper.toResponseDTO(product);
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
        if (!existingProduct.getSku().equals(dto.getSku())
                && productRepository.existsBySku(dto.getSku())) {

            throw new DuplicateSkuException(dto.getSku());
        }

        if (dto.getBarcode() != null
                && !dto.getBarcode().isBlank()
                && !dto.getBarcode().equals(existingProduct.getBarcode())
                && productRepository.existsByBarcode(dto.getBarcode())) {

            throw new DuplicateBarcodeException(dto.getBarcode());
        }
        existingProduct.setName(dto.getName());
        existingProduct.setDescription(dto.getDescription());
        existingProduct.setPrice(dto.getPrice());
        existingProduct.setQuantity(dto.getQuantity());
        existingProduct.setSku(dto.getSku());
        existingProduct.setBarcode(dto.getBarcode());
        existingProduct.setImageUrl(dto.getImageUrl());
        existingProduct.setMinStock(dto.getMinStock());
        existingProduct.setMaxStock(dto.getMaxStock());
        existingProduct.setStatus(dto.getStatus());
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException(dto.getCategoryId()));
        existingProduct.setCategory(category);
        Supplier supplier = supplierRepository.findById(dto.getSupplierId())
                .orElseThrow(() -> new SupplierNotFoundException(dto.getSupplierId()));
        existingProduct.setSupplier(supplier);
        Product updatedProduct = productRepository.save(existingProduct);
        return ProductMapper.toResponseDTO(updatedProduct);
    }

    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(id));
        productRepository.delete(product);
    }

    public Page<ProductResponseDTO> getProducts(ProductSearchRequest request) {
        Sort sort = request.getDirection().equalsIgnoreCase("desc")
                ? Sort.by(request.getSortBy()).descending()
                : Sort.by(request.getSortBy()).ascending();
        Pageable pageable = PageRequest.of(request.getPage(), request.getSize(), sort);
        Specification<Product> specification = Specification.unrestricted();
        if (request.getKeyword() != null && !request.getKeyword().isBlank()) {
            specification = specification.and(ProductSpecification.hasName(request.getKeyword()));
        }
        if (request.getMinPrice() != null && request.getMaxPrice() != null) {
            specification = specification.and(ProductSpecification.hasPriceBetween(
                            request.getMinPrice(),
                            request.getMaxPrice()));
        }
        if (request.getMinQuantity() != null) {
            specification = specification.and(
                    ProductSpecification.hasMinimumQuantity(request.getMinQuantity()));
        }
        if (request.getMaxQuantity() != null) {
            specification = specification.and(
                    ProductSpecification.hasMaximumQuantity(request.getMaxQuantity()));
        }
        if (request.getSku() != null && !request.getSku().isBlank()) {
            specification = specification.and(
                    ProductSpecification.hasSku(request.getSku()));
        }
        if (request.getStatus() != null) {
            specification = specification.and(
                    ProductSpecification.hasStatus(request.getStatus()));
        }
        if (request.getCategoryId() != null) {
            specification = specification.and(
                    ProductSpecification.hasCategory(request.getCategoryId()));
        }
        if (request.getSupplierId() != null) {
            specification = specification.and(
                    ProductSpecification.hasSupplier(request.getSupplierId()));
        }
        return productRepository
                .findAll(specification, pageable)
                .map(ProductMapper::toResponseDTO);
    }
}