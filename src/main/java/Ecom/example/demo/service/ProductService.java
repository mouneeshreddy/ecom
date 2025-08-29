package Ecom.example.demo.service;

import Ecom.example.demo.models.Products;
import Ecom.example.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

        private final ProductRepository repository;

        public ProductService(ProductRepository repository) {
                this.repository = repository;
        }

        public List<Products> getAllProducts() {
                return repository.findAll();
        }

        public Optional<Products> getProductById(String id) {
                return repository.findById(id);
        }

        public void createProduct(Products product) {
                repository.save(product);
        }

        public void updateProduct(String id, Products product) {
                product.setId(id);
                repository.update(product);
        }

        public void deleteProduct(String id) {
                repository.delete(id);
        }
}
