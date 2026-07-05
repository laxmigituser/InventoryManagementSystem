package com.lns.inventory.controller;

import com.lns.inventory.dto.response.CategoryStatisticsDTO;
import com.lns.inventory.dto.response.DashboardResponseDTO;
import com.lns.inventory.dto.response.ProductSummaryDTO;
import com.lns.inventory.dto.response.SupplierStatisticsDTO;
import com.lns.inventory.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping
    public DashboardResponseDTO getDashboard() {

        return dashboardService.getDashboard();
    }

    @GetMapping("/low-stock")
    public List<ProductSummaryDTO> getLowStockProducts() {
        return dashboardService.getLowStockProducts();
    }

    @GetMapping("/out-of-stock")
    public List<ProductSummaryDTO> getOutOfStockProducts() {

        return dashboardService.getOutOfStockProducts();
    }

    @GetMapping("/category-summary")
    public List<CategoryStatisticsDTO> getProductsByCategory() {

        return dashboardService.getProductsByCategory();
    }

    @GetMapping("/supplier-summary")
    public List<SupplierStatisticsDTO> getProductsBySupplier() {

        return dashboardService.getProductsBySupplier();
    }
}
