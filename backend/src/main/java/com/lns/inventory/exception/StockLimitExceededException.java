package com.lns.inventory.exception;

public class StockLimitExceededException extends RuntimeException {

    public StockLimitExceededException(String productName,
                                       Integer maxStock,
                                       Integer requestedStock) {

        super(String.format(
                "Stock limit exceeded for product '%s'. Maximum allowed: %d, Requested stock: %d",
                productName,
                maxStock,
                requestedStock));
    }
}