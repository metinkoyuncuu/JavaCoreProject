package com.example.CoreProject.Core.Repositories;

public interface IEntity<TId, TDate> {
    TId getId();
    void setId(TId id);

    TDate getCreatedDate();
    void setCreatedDate(TDate createdDate);

    TDate getUpdatedDate();
    void setUpdatedDate(TDate updatedDate);

}