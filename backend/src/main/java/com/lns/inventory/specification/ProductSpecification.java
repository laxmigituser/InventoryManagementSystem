package com.lns.inventory.specification;

import com.lns.inventory.entity.Product;
import com.lns.inventory.entity.enums.ProductStatus;
import org.springframework.data.jpa.domain.Specification;
import java.math.BigDecimal;

public class ProductSpecification {

    public static Specification<Product> hasName(String keyword) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("name")),
                        "%" + keyword.toLowerCase() + "%"
                );
    }
    public static Specification<Product> hasPriceBetween(BigDecimal min, BigDecimal max) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.between(root.get("price"), min, max);
    }
    public static Specification<Product> hasMinimumQuantity(Integer quantity) {
        return (root, query, builder) ->
                builder.greaterThanOrEqualTo(root.get("quantity"), quantity);
    }
    public static Specification<Product> hasMaximumQuantity(Integer quantity) {
        return (root, query, builder) ->
                builder.lessThanOrEqualTo(root.get("quantity"), quantity);
    }
    public static Specification<Product> hasSku(String sku) {
        return (root, query, cb) ->
                sku == null || sku.isBlank()
                        ? null
                        : cb.like(
                        cb.lower(root.get("sku")),
                        "%" + sku.toLowerCase() + "%"
                );
    }

    public static Specification<Product> hasStatus(ProductStatus status) {
        return (root, query, cb) ->
                status == null
                        ? null
                        : cb.equal(
                        root.get("status"),
                        status
                );
    }

    public static Specification<Product> hasCategory(Long categoryId) {
        return (root, query, cb) ->
                categoryId == null
                        ? null
                        : cb.equal(
                        root.get("category").get("id"),
                        categoryId
                );
    }

    public static Specification<Product> hasSupplier(Long supplierId) {
        return (root, query, cb) ->
                supplierId == null
                        ? null
                        : cb.equal(
                        root.get("supplier").get("id"),
                        supplierId
                );
    }

    
}
