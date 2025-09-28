package com.example.CoreProject.Core.Repositories.DataSeeding;

import java.util.List;

public interface IDataSeeder<T> {
    List<T> createSeedData();
    void seedData();
    boolean shouldSeed();
}
