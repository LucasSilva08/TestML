package com.hackerrank.sample.service;

import com.hackerrank.sample.exception.BadResourceRequestException;
import com.hackerrank.sample.exception.NoSuchResourceFoundException;
import com.hackerrank.sample.model.Product;
import com.hackerrank.sample.repository.ProductRepository;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("ProductService")
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Override
    public void deleteAllProducts() {
        productRepository.deleteAllInBatch();
    }

    @Override
    public void deleteProductById(Long id) {

        if (!productRepository.existsById(id)) {
            throw new NoSuchResourceFoundException("The product with the ID " + id + " was not found.");
        }
        productRepository.deleteById(id);
    }

    @Override
    public Product createProduct(Product product) {
       return productRepository.save(product);
    }

    @Override
    public Product getProductById(Long id) {
        Optional<Product> product = productRepository.findById(id);

        if (product.isEmpty()) {
            throw new NoSuchResourceFoundException("The product with the ID " + id +" was not found.");
        }

        return product.get();
    }

    @Override
    public List<Product> getAllProducts() {

        return productRepository.findAll();
    }

    @Override
    public Map<String, Object> compareProducts(Long id1, Long id2) {

        Product p1 = getProductById(id1);
        Product p2 = getProductById(id2);

        Map<String, Object> result = new LinkedHashMap<>();//se utiliza LinkedHashMap porque en HashMap los valores sin un orden

        if(Objects.isNull(p1) || Objects.isNull(p2)){
            throw new NoSuchResourceFoundException("One or both products not found");
        }

        result.put("product1", p1);
        result.put("product2", p2);

        result.put("samePrice", Objects.equals(p1.getPrice(), p2.getPrice()));
        result.put("sameRating", Objects.equals(p1.getRating(), p2.getRating()));
        result.put("sameDescription", Objects.equals(p1.getDescription(), p2.getDescription()));

        return result;
    }
}
