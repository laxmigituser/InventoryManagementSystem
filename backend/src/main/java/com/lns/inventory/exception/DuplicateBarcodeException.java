package com.lns.inventory.exception;

public class DuplicateBarcodeException extends RuntimeException {

    public DuplicateBarcodeException(String barcode) {
        super("Product with Barcode '" + barcode + "' already exists.");
    }
}