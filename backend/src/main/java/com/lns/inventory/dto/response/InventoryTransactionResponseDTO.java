package com.lns.inventory.dto.response;

import com.lns.inventory.entity.enums.InventoryTransactionType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class InventoryTransactionResponseDTO {

    private Long id;

    private Long productId;

    private String productName;

    private InventoryTransactionType transactionType;

    private Integer quantity;

    private Integer previousQuantity;

    private Integer newQuantity;

    private String remarks;

    private LocalDateTime transactionDate;
}