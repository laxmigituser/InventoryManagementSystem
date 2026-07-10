package com.lns.inventory.service;

import com.lns.inventory.dto.response.CategoryStatisticsDTO;
import com.lns.inventory.dto.response.DashboardResponseDTO;
import com.lns.inventory.dto.response.ProductSummaryDTO;
import com.lns.inventory.dto.response.SupplierStatisticsDTO;
import com.lns.inventory.entity.Product;
import com.lns.inventory.entity.enums.ProductStatus;
import com.lns.inventory.repository.CategoryRepository;
import com.lns.inventory.repository.CustomerRepository;
import com.lns.inventory.repository.ProductRepository;
import com.lns.inventory.repository.SupplierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final SupplierRepository supplierRepository;
    private final CustomerRepository customerRepository;

    public DashboardResponseDTO getDashboard() {

        long totalProducts = productRepository.count();

        long activeProducts =
                productRepository.countByStatus(ProductStatus.ACTIVE);

        long inactiveProducts =
                productRepository.countByStatus(ProductStatus.INACTIVE);

        long lowStockProducts =
                productRepository.countLowStockProducts();

        long outOfStockProducts =
                productRepository.countByQuantity(0);

        long totalCategories =
                categoryRepository.count();

        long totalSuppliers =
                supplierRepository.count();

        long totalCustomers =
                customerRepository.count();

        List<Product> topProducts =
                productRepository.findTop5ByOrderByPriceDesc();

        BigDecimal inventoryValue = productRepository.calculateInventoryValue();

        List<ProductSummaryDTO> productSummary =
                topProducts.stream()
                        .map(this::mapToSummary)
                        .toList();

        return DashboardResponseDTO.builder()
                .totalProducts(totalProducts)
                .activeProducts(activeProducts)
                .inactiveProducts(inactiveProducts)
                .lowStockProducts(lowStockProducts)
                .outOfStockProducts(outOfStockProducts)
                .totalCategories(totalCategories)
                .totalSuppliers(totalSuppliers)
                .totalCustomers(totalCustomers)
                .inventoryValue(inventoryValue)
                .topProducts(productSummary)
                .build();
    }

    private BigDecimal calculateInventoryValue() {

        return productRepository.findAll()
                .stream()
                .map(product ->
                        product.getPrice().multiply(
                                BigDecimal.valueOf(product.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private ProductSummaryDTO mapToSummary(Product product) {

        return ProductSummaryDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .sku(product.getSku())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .build();
    }

    public List<ProductSummaryDTO> getLowStockProducts() {

        return productRepository.findLowStockProducts()
                .stream()
                .map(this::mapToSummary)
                .toList();
    }

    public List<ProductSummaryDTO> getOutOfStockProducts() {

        return productRepository.findByQuantity(0)
                .stream()
                .map(this::mapToSummary)
                .toList();
    }

    public List<CategoryStatisticsDTO> getProductsByCategory() {

        return productRepository.getProductsByCategory()
                .stream()
                .map(row -> CategoryStatisticsDTO.builder()
                        .categoryName((String) row[0])
                        .totalProducts((Long) row[1])
                        .build())
                .toList();
    }

    public List<SupplierStatisticsDTO> getProductsBySupplier() {

        return productRepository.getProductsBySupplier()
                .stream()
                .map(row -> SupplierStatisticsDTO.builder()
                        .supplierName((String) row[0])
                        .totalProducts((Long) row[1])
                        .build())
                .toList();
    }
}
