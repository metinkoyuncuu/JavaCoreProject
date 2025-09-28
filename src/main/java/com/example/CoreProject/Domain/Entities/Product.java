package com.example.CoreProject.Domain.Entities;


import com.example.CoreProject.Core.Repositories.BaseEntity;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "PRODUCTS",
        uniqueConstraints = {
            @UniqueConstraint(name = "PK_PRODUCTS", columnNames = {"ID"})
       })
public class Product extends BaseEntity<Long> {

    @Column(name = "NAME", nullable = false, length = 200)
    private String name;

    @Column(name = "DESCRIPTION", length = 1000)
    private String description;

    @Column(name = "PRICE", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "STOCKQUANTITY", nullable = false)
    private Integer stockQuantity;

    @Column(name = "ISACTIVE", nullable = false)
    private Boolean isActive;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CATEGORYID", nullable = false, foreignKey = @ForeignKey(name = "FK_PRODUCT_CATEGORY"))
    private Category category;

    public Product() {
        super();
        this.isActive = true;
        this.stockQuantity = 0;
    }

    public Product(String name, String description, BigDecimal price,  Category category) {
        this();
        this.name = name;
        this.description = description;
        this.price = price;

        this.category = category;

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + getId() +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", stockQuantity=" + stockQuantity +
                ", isActive=" + isActive +
                ", categoryId=" + (category != null ? category.getId() : null) +
                ", createdDate=" + getCreatedDate() +
                '}';
    }
}