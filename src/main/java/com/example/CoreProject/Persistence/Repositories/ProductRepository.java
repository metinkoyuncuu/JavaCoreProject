package com.example.CoreProject.Persistence.Repositories;

import com.example.CoreProject.Core.Repositories.IAsyncRepository;
import com.example.CoreProject.Core.Repositories.IRepository;
import com.example.CoreProject.Domain.Entities.Category;
import com.example.CoreProject.Domain.Entities.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository
        extends
            IRepository<Product, Long>,
            IAsyncRepository<Product, Long>
{

    List<Product> findByCategoryIdAndDeletedDateIsNull(Long categoryId);

    List<Product> findByPriceBetweenAndDeletedDateIsNull(BigDecimal minPrice, BigDecimal maxPrice);

    @Query("SELECT p FROM Product p WHERE p.stockQuantity > 0 AND p.deletedDate IS NULL")
    List<Product> findInStockProducts();

    @Query("SELECT p FROM Product p WHERE p.category.id = :categoryId AND p.isActive = true AND p.deletedDate IS NULL")
    Page<Product> findActiveByCategoryId(@Param("categoryId") Long categoryId, Pageable pageable);

    // Result pattern için ek metodlar
    List<Product> findByIsActiveTrue();

    List<Product> findByIsActiveTrueAndDeletedDateIsNull();

    @Query("SELECT p FROM Product p WHERE p.name LIKE %:name% AND p.deletedDate IS NULL")
    List<Product> findByNameContaining(@Param("name") String name);

    @Query("SELECT COUNT(p) FROM Product p WHERE p.isActive = true AND p.deletedDate IS NULL")
    long countActiveProducts();
}