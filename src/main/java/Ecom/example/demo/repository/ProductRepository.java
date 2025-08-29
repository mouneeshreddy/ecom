package Ecom.example.demo.repository;

import Ecom.example.demo.models.Products;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.enhanced.dynamodb.model.QueryConditional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepository {

    private final DynamoDbTable<Products> productsTable;

    public ProductRepository(DynamoDbEnhancedClient enhancedClient) {
        this.productsTable = enhancedClient.table("Products", TableSchema.fromBean(Products.class));
    }

    public List<Products> findAll() {
        List<Products> products = new ArrayList<>();
        productsTable.scan().items().forEach(products::add);
        return products;
    }

    public Optional<Products> findById(String id) {
        Products product = productsTable.getItem(r -> r.key(k -> k.partitionValue(id)));
        return Optional.ofNullable(product);
    }

    public void save(Products product) {
        productsTable.putItem(product);
    }

    public void update(Products product) {
        productsTable.updateItem(product);
    }

    public void delete(String id) {
        productsTable.deleteItem(r -> r.key(k -> k.partitionValue(id)));
    }
}
