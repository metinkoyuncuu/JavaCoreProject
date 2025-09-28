package com.example.CoreProject.Application.Services;

import com.example.CoreProject.Core.Results.DataResult;
import com.example.CoreProject.Core.Results.ListResult;
import com.example.CoreProject.Core.Results.Result;
import com.example.CoreProject.Domain.Entities.Product;
import com.example.CoreProject.Persistence.Repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ListResult<Product> getAllProducts() {
        try {
            List<Product> products = productRepository.findAll();

            if (products.isEmpty()) {
                return ListResult.success(products, "Hiç ürün bulunamadı");
            }

            return ListResult.success(products, "Ürünler başarıyla listelendi");
        } catch (Exception e) {
            return ListResult.errorList("Ürünler listelenirken bir hata oluştu: " + e.getMessage());
        }
    }

    public DataResult<Product> getProductById(Long id) {
        try {
            if (id == null || id <= 0) {
                return DataResult.errorData("Geçersiz ürün ID'si");
            }

            Optional<Product> product = productRepository.findById(id);

            if (product.isPresent()) {
                return DataResult.success(product.get(), "Ürün başarıyla bulundu");
            } else {
                return DataResult.errorData("Ürün bulunamadı");
            }
        } catch (Exception e) {
            return DataResult.errorData("Ürün aranırken bir hata oluştu: " + e.getMessage());
        }
    }

    public DataResult<Product> addProduct(Product product) {
        try {
            if (product == null) {
                return DataResult.errorData("Ürün bilgisi boş olamaz");
            }

            if (product.getName() == null || product.getName().trim().isEmpty()) {
                return DataResult.errorData("Ürün adı boş olamaz");
            }

            if (product.getPrice() == null || product.getPrice().doubleValue() <= 0) {
                return DataResult.errorData("Ürün fiyatı 0'dan büyük olmalıdır");
            }

            Product savedProduct = productRepository.save(product);
            return DataResult.success(savedProduct, "Ürün başarıyla eklendi");
        } catch (Exception e) {
            return DataResult.errorData("Ürün eklenirken bir hata oluştu: " + e.getMessage());
        }
    }

    public DataResult<Product> updateProduct(Product product) {
        try {
            if (product == null || product.getId() == null) {
                return DataResult.errorData("Güncellenecek ürün bilgisi eksik");
            }

            Optional<Product> existingProduct = productRepository.findById(product.getId());
            if (!existingProduct.isPresent()) {
                return DataResult.errorData("Güncellenecek ürün bulunamadı");
            }

            Product updatedProduct = productRepository.save(product);
            return DataResult.success(updatedProduct, "Ürün başarıyla güncellendi");
        } catch (Exception e) {
            return DataResult.errorData("Ürün güncellenirken bir hata oluştu: " + e.getMessage());
        }
    }

    public Result deleteProduct(Long id) {
        try {
            if (id == null || id <= 0) {
                return Result.error("Geçersiz ürün ID'si");
            }

            Optional<Product> product = productRepository.findById(id);
            if (!product.isPresent()) {
                return Result.error("Silinecek ürün bulunamadı");
            }

            productRepository.deleteById(id);
            return Result.success("Ürün başarıyla silindi");
        } catch (Exception e) {
            return Result.error("Ürün silinirken bir hata oluştu: " + e.getMessage());
        }
    }

    public ListResult<Product> getActiveProducts() {
        try {
            List<Product> products = productRepository.findByIsActiveTrue();
            return ListResult.success(products, "Aktif ürünler başarıyla listelendi");
        } catch (Exception e) {
            return ListResult.errorList("Aktif ürünler listelenirken bir hata oluştu: " + e.getMessage());
        }
    }
}
