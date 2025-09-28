package com.example.CoreProject.Core.Repositories;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@MappedSuperclass
public abstract class BaseEntity<TId> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    protected TId id;

    @Column(name = "CREATEDDATE", nullable = false)
    protected LocalDateTime createdDate;

    @Column(name = "UPDATEDDATE",nullable = true)
    protected LocalDateTime updatedDate;

    @Column(name = "DELETEDDATE",nullable = true)
    protected LocalDateTime deletedDate;

    protected BaseEntity() {
        this.createdDate = LocalDateTime.now();
    }


    public TId getId() {
        return id;
    }

    public void setId(TId id) {
        this.id = id;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDateTime getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(LocalDateTime updatedDate) {
        this.updatedDate = updatedDate;
    }

    public LocalDateTime getDeletedDate() {
        return deletedDate;
    }

    public void setDeletedDate(LocalDateTime deletedDate) {
        this.deletedDate = deletedDate;
    }

    public void delete() {
        this.deletedDate = LocalDateTime.now();
        this.updatedDate = LocalDateTime.now();
    }

    public boolean isDeleted() {
        return this.deletedDate != null;
    }

    public void update() {
        this.updatedDate = LocalDateTime.now();
    }
}