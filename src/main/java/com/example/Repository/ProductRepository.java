package com.example.repository;

import com.ecommerce.entity.Product;
import com.ecommerce.entity.ProductCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // Find active products by category
    Page<Product> findByCategoryAndActiveTrue(ProductCategory category, Pageable pageable);
    
    // Find products by name containing (case insensitive)
    Page<Product> findByNameContainingIgnoreCaseAndActiveTrue(String name, Pageable pageable);
    
    // Find products by price range
    @Query("SELECT p FROM Product p WHERE p.price BETWEEN :minPrice AND :maxPrice AND p.active = true")
    Page<Product> findByPriceRange(@Param("minPrice") BigDecimal minPrice, 
                                  @Param("maxPrice") BigDecimal maxPrice, 
                                  Pageable pageable);
    
    // Find products with stock available
    Page<Product> findByStockQuantityGreaterThanAndActiveTrue(Integer quantity, Pageable pageable);
    
    // Find all active products
    Page<Product> findByActiveTrue(Pageable pageable);
    
    // Check if product exists by name
    boolean existsByNameAndIdNot(String name, Long id);
}