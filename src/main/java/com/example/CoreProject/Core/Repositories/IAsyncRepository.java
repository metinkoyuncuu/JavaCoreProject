package com.example.CoreProject.Core.Repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Async;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public interface IAsyncRepository<T, ID> {

    @Async
    CompletableFuture<List<T>> findAllActiveAsync();

    @Async
    CompletableFuture<Page<T>> findAllActiveAsync(Pageable pageable);

    @Async
    CompletableFuture<Optional<T>> findActiveByIdAsync(ID id);

    @Async
    CompletableFuture<T> saveAsync(T entity);

    @Async
    CompletableFuture<List<T>> saveAllAsync(List<T> entities);

    @Async
    CompletableFuture<Void> softDeleteAsync(ID id);

    @Async
    CompletableFuture<Void> softDeleteAllAsync(List<ID> ids);

    @Async
    CompletableFuture<Void> restoreAsync(ID id);

    @Async
    CompletableFuture<Long> countActiveAsync();

    @Async
    CompletableFuture<Long> countDeletedAsync();

    @Async
    CompletableFuture<List<T>> findByCreatedDateBetweenAsync(LocalDateTime start, LocalDateTime end);

    @Async
    CompletableFuture<Void> bulkUpdateAsync(List<ID> ids, String fieldName, Object value);

    @Async
    CompletableFuture<List<T>> findAllByIdsAsync(List<ID> ids);
}