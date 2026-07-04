package com.lns.inventory.specification;

import com.lns.inventory.entity.Supplier;
import org.springframework.data.jpa.domain.Specification;

public class SupplierSpecification {

    public static Specification<Supplier> hasCompanyName(String companyName) {
        return (root, query, cb) ->
                companyName == null || companyName.isBlank() ? null : cb.like(cb.lower(root.get("companyName")),
                        "%" + companyName.toLowerCase() + "%"
                );
    }

    public static Specification<Supplier> hasCity(String city) {
        return (root, query, cb) ->
                city == null || city.isBlank() ? null : cb.equal(cb.lower(root.get("city")), city.toLowerCase());
    }

    public static Specification<Supplier> hasStatus(Boolean status) {
        return (root, query, cb) ->
                status == null ? null : cb.equal(root.get("status"), status);
    }
}