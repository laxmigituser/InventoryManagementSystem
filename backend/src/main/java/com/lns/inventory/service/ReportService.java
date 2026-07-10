package com.lns.inventory.service;

import com.lns.inventory.dto.response.CategoryReportDTO;
import com.lns.inventory.dto.response.InventoryValuationDTO;
import com.lns.inventory.dto.response.StockReportDTO;
import com.lns.inventory.dto.response.SupplierReportDTO;
import com.lns.inventory.entity.Product;
import com.lns.inventory.mapper.StockReportMapper;
import com.lns.inventory.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final ProductRepository productRepository;

    public List<StockReportDTO> getStockReport() {

        return productRepository.findAll()
                .stream()
                .map(StockReportMapper::toResponseDTO)
                .toList();
    }

    public List<CategoryReportDTO> getCategoryReport() {

        return productRepository.getCategorySummary()
                .stream()
                .map(row -> CategoryReportDTO.builder()
                        .categoryId((Long) row[0])
                        .categoryName((String) row[1])
                        .totalProducts((Long) row[2])
                        .totalQuantity(((Number) row[3]).intValue())
                        .build())
                .toList();
    }

    public List<SupplierReportDTO> getSupplierReport() {

        return productRepository.getSupplierSummary()
                .stream()
                .map(row -> SupplierReportDTO.builder()
                        .supplierId((Long) row[0])
                        .supplierName((String) row[1])
                        .totalProducts((Long) row[2])
                        .totalQuantity(((Number) row[3]).intValue())
                        .build())
                .toList();
    }

    public InventoryValuationDTO getInventoryValuation() {

        List<Product> products = productRepository.findAll();

        long totalProducts = products.size();

        int totalQuantity = products.stream()
                .mapToInt(Product::getQuantity)
                .sum();

        BigDecimal totalInventoryValue = products.stream()
                .map(product -> product.getPrice()
                        .multiply(BigDecimal.valueOf(product.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return InventoryValuationDTO.builder()
                .totalProducts(totalProducts)
                .totalQuantity(totalQuantity)
                .totalInventoryValue(totalInventoryValue)
                .build();
    }

    public List<StockReportDTO> getLowStockReport() {

        return productRepository.findLowStockProducts()
                .stream()
                .map(StockReportMapper::toResponseDTO)
                .toList();
    }

}