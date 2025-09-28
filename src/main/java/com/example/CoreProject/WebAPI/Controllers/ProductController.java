package com.example.CoreProject.WebAPI.Controllers;

import com.example.CoreProject.Application.Services.ProductService;
import com.example.CoreProject.Core.Results.DataResult;
import com.example.CoreProject.Core.Results.ListResult;
import com.example.CoreProject.Core.Results.Result;
import com.example.CoreProject.Domain.Entities.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<ListResult<Product>> getAllProducts() {
        ListResult<Product> result = productService.getAllProducts();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DataResult<Product>> getProductById(@PathVariable Long id) {
        DataResult<Product> result = productService.getProductById(id);
        return ResponseEntity.ok(result);
    }

    @PostMapping
    public ResponseEntity<DataResult<Product>> addProduct(@RequestBody Product product) {
        DataResult<Product> result = productService.addProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DataResult<Product>> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        product.setId(id);
        DataResult<Product> result = productService.updateProduct(product);
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Result> deleteProduct(@PathVariable Long id) {
        Result result = productService.deleteProduct(id);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/active")
    public ResponseEntity<ListResult<Product>> getActiveProducts() {
        ListResult<Product> result = productService.getActiveProducts();
        return ResponseEntity.ok(result);
    }
}
