package com.lns.inventory.dto.request;

import com.lns.inventory.entity.enums.InventoryTransactionType;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class InventoryTransactionSearchRequest {

    private Long productId;

    private InventoryTransactionType transactionType;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fromDate;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate toDate;

    private int page = 0;

    private int size = 10;

    private String sortBy = "transactionDate";

    private String direction = "desc";
}
