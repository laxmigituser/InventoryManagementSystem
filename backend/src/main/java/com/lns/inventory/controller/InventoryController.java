package com.lns.inventory.controller;

import com.lns.inventory.dto.request.InventoryAdjustmentRequestDTO;
import com.lns.inventory.dto.request.InventoryRequestDTO;
import com.lns.inventory.dto.request.InventoryTransactionSearchRequest;
import com.lns.inventory.dto.response.InventoryAlertResponseDTO;
import com.lns.inventory.dto.response.InventoryTransactionResponseDTO;
import com.lns.inventory.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/stock-in")
    public InventoryTransactionResponseDTO stockIn(
            @Valid @RequestBody InventoryRequestDTO request) {

        return inventoryService.stockIn(request);
    }

    @PostMapping("/stock-out")
    public InventoryTransactionResponseDTO stockOut(
            @Valid @RequestBody InventoryRequestDTO request) {
        return inventoryService.stockOut(request);
    }

    @PostMapping("/adjustment")
    public InventoryTransactionResponseDTO adjustStock(
            @Valid @RequestBody InventoryAdjustmentRequestDTO request) {
        return inventoryService.adjustStock(request);
    }

    @GetMapping("/transactions")
    public Page<InventoryTransactionResponseDTO> getTransactions(
            InventoryTransactionSearchRequest request) {
        return inventoryService.getTransactions(request);
    }

    @GetMapping("/alerts/low-stock")
    public List<InventoryAlertResponseDTO> getLowStockProducts() {

        return inventoryService.getLowStockProducts();
    }

    @GetMapping("/alerts/out-of-stock")
    public List<InventoryAlertResponseDTO> getOutOfStockProducts() {

        return inventoryService.getOutOfStockProducts();
    }

    @GetMapping("/alerts/near-max-stock")
    public List<InventoryAlertResponseDTO> getNearMaxStockProducts() {

        return inventoryService.getNearMaxStockProducts();
    }
}