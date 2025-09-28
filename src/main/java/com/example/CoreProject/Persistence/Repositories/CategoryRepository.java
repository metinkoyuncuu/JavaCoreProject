package com.example.CoreProject.Persistence.Repositories;


import com.example.CoreProject.Core.Repositories.IRepository;
import com.example.CoreProject.Core.Repositories.IAsyncRepository;
import com.example.CoreProject.Domain.Entities.Category;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Repository
public interface CategoryRepository
        extends
            IRepository<Category, Long>,
            IAsyncRepository<Category, Long>
{

    List<Category> findByNameContainingAndDeletedDateIsNull(String name);

    @Query("SELECT c FROM Category c WHERE c.isActive = true AND c.deletedDate IS NULL")
    List<Category> findActiveCategories();

    @Query("SELECT c FROM Category c WHERE c.name = :name AND c.deletedDate IS NULL")
    Category findByNameActive(@Param("name") String name);

    @Async("taskExecutor")
    @Query("SELECT c FROM Category c WHERE c.isActive = true AND c.deletedDate IS NULL")
    CompletableFuture<List<Category>> findActiveCategoriesAsync();

    @Async("taskExecutor")
    @Query("SELECT c FROM Category c WHERE c.name = :name AND c.deletedDate IS NULL")
    CompletableFuture<Category> findByNameActiveAsync(@Param("name") String name);

    @Async("taskExecutor")
    @Query("SELECT c FROM Category c WHERE c.name LIKE %:name% AND c.deletedDate IS NULL")
    CompletableFuture<List<Category>> findByNameContainingAndDeletedDateIsNullAsync(@Param("name") String name);
}