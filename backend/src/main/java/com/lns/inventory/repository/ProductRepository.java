package com.lns.inventory.repository;

import com.lns.inventory.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import java.math.BigDecimal;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> ,
        JpaSpecificationExecutor<Product> {
    boolean existsByCategoryId(Long categoryId);
    long countByQuantityLessThan(Integer quantity);
    boolean existsBySku(String sku);
    boolean existsByBarcode(String barcode);
}