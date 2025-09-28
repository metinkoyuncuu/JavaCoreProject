package com.example.CoreProject.Core.Repositories.DataSeeding;

import com.example.CoreProject.Core.Repositories.IRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public abstract class BaseDataSeeder<T, ID> implements IDataSeeder<T> {

    protected final IRepository<T, ID> repository;

    protected BaseDataSeeder(IRepository<T, ID> repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public void seedData() {
        if (shouldSeed()) {
            List<T> seedData = createSeedData();
            for (T entity : seedData) {
                repository.save(entity);
            }
            System.out.println(getEntityName() + " seed data added successfully! (" + seedData.size() + " records)");
        } else {
            System.out.println(getEntityName() + " seed data already exists, skipping insertion.");
        }
    }

    @Override
    public boolean shouldSeed() {
        return repository.findAll().isEmpty();
    }

    protected abstract String getEntityName();
}
