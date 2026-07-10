package com.lns.inventory.specification;

import com.lns.inventory.entity.InventoryTransaction;
import com.lns.inventory.entity.enums.InventoryTransactionType;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;

public class InventoryTransactionSpecification {

    public static Specification<InventoryTransaction> hasProduct(Long productId) {
        return (root, query, cb) ->
                productId == null
                        ? null
                        : cb.equal(root.get("product").get("id"), productId);
    }

    public static Specification<InventoryTransaction> hasTransactionType(
            InventoryTransactionType transactionType) {
        return (root, query, cb) ->
                transactionType == null
                        ? null
                        : cb.equal(root.get("transactionType"), transactionType);
    }

    public static Specification<InventoryTransaction> fromDate(
            LocalDateTime fromDate) {
        return (root, query, cb) ->
                fromDate == null
                        ? null
                        : cb.greaterThanOrEqualTo(
                        root.get("transactionDate"),
                        fromDate);
    }

    public static Specification<InventoryTransaction> toDate(
            LocalDateTime toDate) {
        return (root, query, cb) ->
                toDate == null
                        ? null
                        : cb.lessThanOrEqualTo(
                        root.get("transactionDate"),
                        toDate);
    }

    

}
