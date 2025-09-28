package com.example.CoreProject.Persistence.DataSeeding;

import com.example.CoreProject.Core.Repositories.DataSeeding.BaseDataSeeder;
import com.example.CoreProject.Core.Repositories.IRepository;
import com.example.CoreProject.Domain.Entities.Category;
import com.example.CoreProject.Domain.Entities.Product;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Component
@Order(2)
public class ProductDataSeeder extends BaseDataSeeder<Product, Long> implements CommandLineRunner {

    private final IRepository<Category, Long> categoryRepository;

    public ProductDataSeeder(IRepository<Product, Long> repository, IRepository<Category, Long> categoryRepository) {
        super(repository);
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<Product> createSeedData() {
        List<Category> categories = categoryRepository.findAll();

        if (categories.isEmpty()) {
            System.out.println("Categories not found! CategoryDataSeeder should run first.");
            return Arrays.asList();
        }

        Category electronicsCategory = categories.stream()
                .filter(c -> c.getName().equals("Electronics"))
                .findFirst()
                .orElse(categories.get(0));

        Category clothingCategory = categories.stream()
                .filter(c -> c.getName().equals("Clothing"))
                .findFirst()
                .orElse(categories.size() > 1 ? categories.get(1) : categories.get(0));

        Category sportsCategory = categories.stream()
                .filter(c -> c.getName().equals("Sports"))
                .findFirst()
                .orElse(categories.get(0));

        return Arrays.asList(
            createProduct("MacBook Pro", "Apple MacBook Pro 14-inch M3 Pro processor", new BigDecimal("52000.00"), 15, electronicsCategory),
            createProduct("iPhone 15 Pro", "Apple iPhone 15 Pro Max 256GB", new BigDecimal("65000.00"), 8, electronicsCategory),
            createProduct("AirPods Pro", "Apple AirPods Pro 2nd Generation", new BigDecimal("8500.00"), 25, electronicsCategory),
            createProduct("Basic T-Shirt", "Cotton basic men's t-shirt", new BigDecimal("199.99"), 100, clothingCategory),
            createProduct("Slim Fit Jeans", "Men's slim fit jeans", new BigDecimal("459.99"), 50, clothingCategory),
            createProduct("Running Shoes", "Nike Air Max running shoes", new BigDecimal("1299.99"), 30, sportsCategory)
        );
    }

    private Product createProduct(String name, String description, BigDecimal price, Integer stockQuantity, Category category) {
        Product product = new Product(name, description, price, category);
        product.setStockQuantity(stockQuantity);
        product.setIsActive(true);
        return product;
    }

    @Override
    protected String getEntityName() {
        return "Product";
    }

    @Override
    public void run(String... args) throws Exception {
        seedData();
    }
}
