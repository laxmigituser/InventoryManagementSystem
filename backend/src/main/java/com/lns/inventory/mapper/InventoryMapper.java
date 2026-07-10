package com.lns.inventory.mapper;

import com.lns.inventory.dto.response.InventoryTransactionResponseDTO;
import com.lns.inventory.entity.InventoryTransaction;

public class InventoryMapper {

    private InventoryMapper() {
    }

    public static InventoryTransactionResponseDTO toResponseDTO(
            InventoryTransaction transaction) {

        return InventoryTransactionResponseDTO.builder()
                .id(transaction.getId())
                .productId(transaction.getProduct().getId())
                .productName(transaction.getProduct().getName())
                .transactionType(transaction.getTransactionType())
                .quantity(transaction.getQuantity())
                .previousQuantity(transaction.getPreviousQuantity())
                .newQuantity(transaction.getNewQuantity())
                .remarks(transaction.getRemarks())
                .transactionDate(transaction.getTransactionDate())
                .build();
    }
}