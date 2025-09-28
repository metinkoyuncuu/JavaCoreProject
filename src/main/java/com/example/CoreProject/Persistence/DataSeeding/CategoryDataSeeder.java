package com.example.CoreProject.Persistence.DataSeeding;

import com.example.CoreProject.Core.Repositories.DataSeeding.BaseDataSeeder;
import com.example.CoreProject.Core.Repositories.IRepository;
import com.example.CoreProject.Domain.Entities.Category;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
@Order(1)
public class CategoryDataSeeder extends BaseDataSeeder<Category, Long> implements CommandLineRunner {

    public CategoryDataSeeder(IRepository<Category, Long> repository) {
        super(repository);
    }

    @Override
    public List<Category> createSeedData() {
        return Arrays.asList(
            new Category("Electronics", "Electronics products category"),
            new Category("Clothing", "Clothing products category"),
            new Category("Home & Living", "Home and living products category"),
            new Category("Sports", "Sports products category"),
            new Category("Books", "Books and stationery products category")
        );
    }

    @Override
    protected String getEntityName() {
        return "Category";
    }

    @Override
    public void run(String... args) throws Exception {
        seedData();
    }
}
