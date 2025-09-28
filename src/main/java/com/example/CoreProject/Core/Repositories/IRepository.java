package com.example.CoreProject.Core.Repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;
import java.util.Optional;

@NoRepositoryBean
public interface IRepository<T, ID> extends JpaRepository<T, ID> {

    List<T> findAllActive();
    Page<T> findAllActive(Pageable pageable);
    Optional<T> findActiveById(ID id);

    void softDelete(ID id);
    void softDeleteAll(List<ID> ids);
    void restore(ID id);

    long countActive();
    long countDeleted();

    List<T> findByCreatedDateBetween(java.time.LocalDateTime start, java.time.LocalDateTime end);
}