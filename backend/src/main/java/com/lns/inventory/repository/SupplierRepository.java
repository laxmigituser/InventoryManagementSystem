package com.lns.inventory.repository;

import com.lns.inventory.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface SupplierRepository extends
        JpaRepository<Supplier, Long>,
        JpaSpecificationExecutor<Supplier> {

    boolean existsBySupplierCode(String supplierCode);

    boolean existsByEmail(String email);

    boolean existsByPhone(String phone);

    Optional<Supplier> findBySupplierCode(String supplierCode);
}