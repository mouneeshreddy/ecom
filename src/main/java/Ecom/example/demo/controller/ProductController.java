package Ecom.example.demo.controller;

import Ecom.example.demo.models.Products;
import Ecom.example.demo.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // 1️⃣ GET /products → list all products
    @GetMapping
    public List<Products> getAllProducts() {
        return service.getAllProducts();
    }

    // 2️⃣ GET /products/{id} → get single product
    @GetMapping("/{id}")
    public ResponseEntity<Products> getProductById(@PathVariable String id) {
        return service.getProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3️⃣ POST /products → add new product
    @PostMapping
    public ResponseEntity<String> createProduct(@RequestBody Products product) {
        if (product.getId() == null || product.getId().isEmpty()) {
            product.setId(UUID.randomUUID().toString()); // auto-generate ID
        }
        service.createProduct(product);
        return ResponseEntity.ok("Product created successfully");
    }

    // 4️⃣ PUT /products/{id} → update product details
    @PutMapping("/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable String id, @RequestBody Products product) {
        product.setId(id); // ensure correct ID
        service.updateProduct(id, product);
        return ResponseEntity.ok("Product updated successfully");
    }

    // 5️⃣ DELETE /products/{id} → remove product
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable String id) {
        service.deleteProduct(id);
        return ResponseEntity.ok("Product deleted successfully");
    }
}
