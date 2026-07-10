package com.lns.inventory.controller;

import com.lns.inventory.dto.response.CategoryReportDTO;
import com.lns.inventory.dto.response.InventoryValuationDTO;
import com.lns.inventory.dto.response.StockReportDTO;
import com.lns.inventory.dto.response.SupplierReportDTO;
import com.lns.inventory.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/stock")
    public List<StockReportDTO> getStockReport() {

        return reportService.getStockReport();
    }

    @GetMapping("/category-summary")
    public List<CategoryReportDTO> getCategoryReport() {

        return reportService.getCategoryReport();
    }

    @GetMapping("/supplier-summary")
    public List<SupplierReportDTO> getSupplierReport() {

        return reportService.getSupplierReport();
    }

    @GetMapping("/inventory-valuation")
    public InventoryValuationDTO getInventoryValuation() {

        return reportService.getInventoryValuation();
    }

    @GetMapping("/low-stock")
    public List<StockReportDTO> getLowStockReport() {

        return reportService.getLowStockReport();
    }

}