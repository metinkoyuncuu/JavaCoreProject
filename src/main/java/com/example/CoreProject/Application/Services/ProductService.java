package com.example.CoreProject.Application.Services;

import com.example.CoreProject.Core.Exceptions.BusinessException;
import com.example.CoreProject.Core.Exceptions.NotFoundException;
import com.example.CoreProject.Core.Exceptions.ValidationException;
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
        List<Product> products = productRepository.findAll();

        if (products.isEmpty()) {
            return ListResult.success(products, "Hiç ürün bulunamadı");
        }

        return ListResult.success(products, "Ürünler başarıyla listelendi");
    }


    public DataResult<Product> getProductById(Long id) {
        if (id == null || id <= 0) {
            throw new ValidationException("Geçersiz ürün ID'si");
        }

        Optional<Product> product = productRepository.findById(id);

        if (!product.isPresent()) {
            throw new NotFoundException("ID: " + id + " olan ürün bulunamadı");
        }

        return DataResult.success(product.get(), "Ürün başarıyla bulundu");
    }

    public DataResult<Product> addProduct(Product product) {
        validateProduct(product);

        if (isProductNameExists(product.getName())) {
            throw new BusinessException("Bu isimde bir ürün zaten mevcut: " + product.getName());
        }

        Product savedProduct = productRepository.save(product);
        return DataResult.success(savedProduct, "Ürün başarıyla eklendi");
    }

    public DataResult<Product> updateProduct(Product product) {
        if (product == null || product.getId() == null) {
            throw new ValidationException("Güncellenecek ürün bilgisi eksik");
        }

        Optional<Product> existingProduct = productRepository.findById(product.getId());
        if (!existingProduct.isPresent()) {
            throw new NotFoundException("Güncellenecek ürün bulunamadı: ID " + product.getId());
        }

        validateProduct(product);

        Product updatedProduct = productRepository.save(product);
        return DataResult.success(updatedProduct, "Ürün başarıyla güncellendi");
    }

    public Result deleteProduct(Long id) {
        if (id == null || id <= 0) {
            throw new ValidationException("Geçersiz ürün ID'si");
        }

        Optional<Product> product = productRepository.findById(id);
        if (!product.isPresent()) {
            throw new NotFoundException("Silinecek ürün bulunamadı: ID " + id);
        }

        if (product.get().getStockQuantity() > 0) {
            throw new BusinessException("Stokta olan ürünler silinemez. Önce stoku sıfırlayın.");
        }

        productRepository.deleteById(id);
        return Result.success("Ürün başarıyla silindi");
    }

    public ListResult<Product> getActiveProducts() {
        List<Product> products = productRepository.findByIsActiveTrue();
        return ListResult.success(products, "Aktif ürünler başarıyla listelendi");
    }

    // Yardımcı metodlar
    private void validateProduct(Product product) {
        if (product == null) {
            throw new ValidationException("Ürün bilgisi boş olamaz");
        }

        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new ValidationException("Ürün adı boş olamaz");
        }

        if (product.getPrice() == null || product.getPrice().doubleValue() <= 0) {
            throw new ValidationException("Ürün fiyatı 0'dan büyük olmalıdır");
        }

        if (product.getStockQuantity() == null || product.getStockQuantity() < 0) {
            throw new ValidationException("Stok miktarı negatif olamaz");
        }
    }

    private boolean isProductNameExists(String name) {
        // Bu metodu repository'nizde implement edebilirsiniz
        // Örnek: return productRepository.existsByName(name);
        return false; // Şimdilik false döndürüyorum
    }
}
