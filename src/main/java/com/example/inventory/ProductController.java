package com.example.inventory;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository repo;

    public ProductController(ProductRepository repo) {
        this.repo = repo;
    }

    // Create Product
    @PostMapping
    public ResponseEntity<Product> create(
            @Valid @RequestBody Product product) {

        product.setId(null);
        return ResponseEntity.status(201)
                .body(repo.save(product));
    }

    // Get All Products
    @GetMapping
    public List<Product> getAll() {
        return repo.findAll();
    }

    // Get Product By ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(
            @PathVariable Long id) {

        return ResponseEntity.of(repo.findById(id));
    }

    // Update Product
    @PutMapping("/{id}")
    public ResponseEntity<Product> update(
            @PathVariable Long id,
            @Valid @RequestBody Product product) {

        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        product.setId(id);
        return ResponseEntity.ok(repo.save(product));
    }

    // Delete Product
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Filter By Category
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(
            @PathVariable String category) {

        return repo.findByCategoryIgnoreCase(category);
    }
}