package com.example.CoreProject.Core.Repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.JpaEntityInformation;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.scheduling.annotation.Async;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class BaseRepository<T extends BaseEntity<ID>, ID>
        extends SimpleJpaRepository<T, ID>
        implements IRepository<T, ID> ,IAsyncRepository<T, ID> {

    @PersistenceContext
    private EntityManager entityManager;

    private final Class<T> entityClass;

    public BaseRepository(JpaEntityInformation<T, ?> entityInformation, EntityManager entityManager) {
        super(entityInformation, entityManager);
        this.entityManager = entityManager;
        this.entityClass = entityInformation.getJavaType();
    }

    @Override
    public List<T> findAllActive() {
        String jpql = "SELECT e FROM " + entityClass.getSimpleName() + " e WHERE e.deletedDate IS NULL";
        return entityManager.createQuery(jpql, entityClass).getResultList();
    }

    @Override
    public Page<T> findAllActive(Pageable pageable) {
        String jpql = "SELECT e FROM " + entityClass.getSimpleName() + " e WHERE e.deletedDate IS NULL";
        Query query = entityManager.createQuery(jpql, entityClass);

        query.setFirstResult((int) pageable.getOffset());
        query.setMaxResults(pageable.getPageSize());

        List<T> content = query.getResultList();
        long total = countActive();

        return new PageImpl<>(content, pageable, total);
    }

    @Override
    public Optional<T> findActiveById(ID id) {
        String jpql = "SELECT e FROM " + entityClass.getSimpleName() +
                " e WHERE e.id = :id AND e.deletedDate IS NULL";
        List<T> results = entityManager.createQuery(jpql, entityClass)
                .setParameter("id", id)
                .getResultList();
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    @Override
    public void softDelete(ID id) {
        Optional<T> entity = findById(id);
        if (entity.isPresent()) {
            T e = entity.get();
            e.delete();
            save(e);
        }
    }

    @Override
    public void softDeleteAll(List<ID> ids) {
        ids.forEach(this::softDelete);
    }

    @Override
    public void restore(ID id) {
        Optional<T> entity = findById(id);
        if (entity.isPresent()) {
            T e = entity.get();
            e.setDeletedDate(null);
            e.update();
            save(e);
        }
    }

    @Override
    public long countActive() {
        String jpql = "SELECT COUNT(e) FROM " + entityClass.getSimpleName() + " e WHERE e.deletedDate IS NULL";
        return (Long) entityManager.createQuery(jpql).getSingleResult();
    }

    @Override
    public long countDeleted() {
        String jpql = "SELECT COUNT(e) FROM " + entityClass.getSimpleName() + " e WHERE e.deletedDate IS NOT NULL";
        return (Long) entityManager.createQuery(jpql).getSingleResult();
    }

    @Override
    public List<T> findByCreatedDateBetween(LocalDateTime start, LocalDateTime end) {
        String jpql = "SELECT e FROM " + entityClass.getSimpleName() +
                " e WHERE e.createdDate BETWEEN :start AND :end AND e.deletedDate IS NULL";
        return entityManager.createQuery(jpql, entityClass)
                .setParameter("start", start)
                .setParameter("end", end)
                .getResultList();
    }

    @Override
    @Async("taskExecutor")
    public CompletableFuture<List<T>> findAllActiveAsync() {
        return CompletableFuture.completedFuture(findAllActive());
    }

    @Override
    @Async("taskExecutor")
    public CompletableFuture<Page<T>> findAllActiveAsync(Pageable pageable) {
        return CompletableFuture.completedFuture(findAllActive(pageable));
    }

    @Override
    @Async("taskExecutor")
    public CompletableFuture<Optional<T>> findActiveByIdAsync(ID id) {
        return CompletableFuture.completedFuture(findActiveById(id));
    }

    @Override
    @Async("taskExecutor")
    public CompletableFuture<T> saveAsync(T entity) {
        return CompletableFuture.completedFuture(save(entity));
    }

    @Override
    @Async("taskExecutor")
    public CompletableFuture<List<T>> saveAllAsync(List<T> entities) {
        return CompletableFuture.completedFuture(saveAll(entities));
    }

    @Override
    @Async("taskExecutor")
    public CompletableFuture<Void> softDeleteAsync(ID id) {
        softDelete(id);
        return CompletableFuture.completedFuture(null);
    }

    @Override
    @Async("taskExecutor")
    public CompletableFuture<Void> softDeleteAllAsync(List<ID> ids) {
        softDeleteAll(ids);
        return CompletableFuture.completedFuture(null);
    }

    @Override
    @Async("taskExecutor")
    public CompletableFuture<Void> restoreAsync(ID id) {
        restore(id);
        return CompletableFuture.completedFuture(null);
    }

    @Override
    @Async("taskExecutor")
    public CompletableFuture<Long> countActiveAsync() {
        return CompletableFuture.completedFuture(countActive());
    }

    @Override
    @Async("taskExecutor")
    public CompletableFuture<Long> countDeletedAsync() {
        return CompletableFuture.completedFuture(countDeleted());
    }

    @Override
    @Async("taskExecutor")
    public CompletableFuture<List<T>> findByCreatedDateBetweenAsync(LocalDateTime start, LocalDateTime end) {
        return CompletableFuture.completedFuture(findByCreatedDateBetween(start, end));
    }

    @Override
    @Async("taskExecutor")
    public CompletableFuture<Void> bulkUpdateAsync(List<ID> ids, String fieldName, Object value) {
        String jpql = "UPDATE " + entityClass.getSimpleName() +
                " e SET e." + fieldName + " = :value, e.updatedDate = :now " +
                " WHERE e.id IN :ids";

        entityManager.createQuery(jpql)
                .setParameter("value", value)
                .setParameter("now", LocalDateTime.now())
                .setParameter("ids", ids)
                .executeUpdate();

        return CompletableFuture.completedFuture(null);
    }

    @Override
    @Async("taskExecutor")
    public CompletableFuture<List<T>> findAllByIdsAsync(List<ID> ids) {
        String jpql = "SELECT e FROM " + entityClass.getSimpleName() +
                " e WHERE e.id IN :ids AND e.deletedDate IS NULL";
        List<T> results = entityManager.createQuery(jpql, entityClass)
                .setParameter("ids", ids)
                .getResultList();
        return CompletableFuture.completedFuture(results);
    }
}