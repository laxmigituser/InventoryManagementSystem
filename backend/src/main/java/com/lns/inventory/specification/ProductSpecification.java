package com.lns.inventory.specification;

import com.lns.inventory.entity.Product;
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
}
