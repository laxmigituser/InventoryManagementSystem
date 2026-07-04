package com.lns.inventory.service;

import com.lns.inventory.dto.response.DashboardResponseDTO;
import com.lns.inventory.repository.CategoryRepository;
import com.lns.inventory.repository.ProductRepository;
import com.lns.inventory.repository.SupplierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final ProductRepository productRepository;

    private final CategoryRepository categoryRepository;

    private final SupplierRepository supplierRepository;

    public DashboardResponseDTO getDashboardSummary() {
        return DashboardResponseDTO.builder()
                .totalProducts(productRepository.count())
                .totalCategories(categoryRepository.count())
                .totalSuppliers(supplierRepository.count())
                .lowStockProducts(
                        productRepository.countByQuantityLessThan(10)
                ).build();
    }
}
