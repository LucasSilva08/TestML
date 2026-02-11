package com.hackerrank.sample.service;

import com.hackerrank.sample.model.Product;
import java.util.List;
import java.util.Map;

public interface ProductService {

    void deleteAllProducts();

    void deleteProductById(Long id);

    Product createProduct(Product product);

    Product getProductById(Long id);

    List<Product> getAllProducts();

    Map<String, Object> compareProducts(Long id1, Long id2);
}
