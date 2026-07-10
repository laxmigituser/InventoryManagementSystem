package com.lns.inventory.repository;

import com.lns.inventory.entity.Product;
import com.lns.inventory.entity.enums.ProductStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> ,
        JpaSpecificationExecutor<Product> {
    boolean existsByCategoryId(Long categoryId);
    long countByQuantityLessThan(Integer quantity);
    boolean existsBySku(String sku);
    boolean existsByBarcode(String barcode);
    long countByStatus(ProductStatus status);
    long countByQuantity(int quantity);
    long countByQuantityLessThanEqual(Integer quantity);
    List<Product> findTop5ByOrderByPriceDesc();
    @Query("""
SELECT COUNT(p)
FROM Product p
WHERE p.quantity <= p.minStock
""")
    long countLowStockProducts();

    @Query("""
SELECT COALESCE(SUM(p.price * p.quantity), 0)
FROM Product p
""")
    BigDecimal calculateInventoryValue();

    @Query(""" 
    SELECT p FROM Product p WHERE p.quantity <= p.minStock ORDER BY p.quantity ASC
    """)
    List<Product> findLowStockProducts();

    List<Product> findByQuantity(Integer quantity);

    @Query("""
SELECT
c.name,
COUNT(p)
FROM Product p
JOIN p.category c
GROUP BY c.name
ORDER BY COUNT(p) DESC
""")
    List<Object[]> getProductsByCategory();

    @Query("""
SELECT
s.companyName,
COUNT(p)
FROM Product p
JOIN p.supplier s
GROUP BY s.companyName
ORDER BY COUNT(p) DESC
""")
    List<Object[]> getProductsBySupplier();

    @Query("""
    SELECT p FROM Product p WHERE p.maxStock IS NOT NULL AND p.quantity >= (p.maxStock * 0.9)
    ORDER BY p.quantity DESC
    """)
    List<Product> findNearMaxStockProducts();

    @Query("""
SELECT
c.id,
c.name,
COUNT(p),
COALESCE(SUM(p.quantity),0)
FROM Product p
JOIN p.category c
GROUP BY c.id,c.name
ORDER BY c.name
""")
    List<Object[]> getCategorySummary();

    @Query("""
SELECT
s.id,
s.companyName,
COUNT(p),
COALESCE(SUM(p.quantity),0)
FROM Product p
JOIN p.supplier s
GROUP BY s.id,s.companyName
ORDER BY s.companyName
""")
    List<Object[]> getSupplierSummary();


}