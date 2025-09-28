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

        if (result.isSuccess()) {
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.badRequest().body(result);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<DataResult<Product>> getProductById(@PathVariable Long id) {
        DataResult<Product> result = productService.getProductById(id);

        if (result.isSuccess()) {
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<DataResult<Product>> addProduct(@RequestBody Product product) {
        DataResult<Product> result = productService.addProduct(product);

        if (result.isSuccess()) {
            return ResponseEntity.status(HttpStatus.CREATED).body(result);
        } else {
            return ResponseEntity.badRequest().body(result);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<DataResult<Product>> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        product.setId(id);
        DataResult<Product> result = productService.updateProduct(product);

        if (result.isSuccess()) {
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.badRequest().body(result);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Result> deleteProduct(@PathVariable Long id) {
        Result result = productService.deleteProduct(id);

        if (result.isSuccess()) {
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.badRequest().body(result);
        }
    }

    @GetMapping("/active")
    public ResponseEntity<ListResult<Product>> getActiveProducts() {
        ListResult<Product> result = productService.getActiveProducts();

        if (result.isSuccess()) {
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.badRequest().body(result);
        }
    }
}
