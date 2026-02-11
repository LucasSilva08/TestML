package com.hackerrank.sample.controller;

import com.hackerrank.sample.model.Product;
import com.hackerrank.sample.service.ProductService;
import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping("/")
    @ResponseBody
    public String home() {
        return "Default Java 21 Project Home Page";
    }

    //Crea Productos
    @RequestMapping(value = "/product", method = RequestMethod.POST, consumes = "application/json")
    public ResponseEntity<Product> createNewProduct(@RequestBody @Valid Product product) {
       Product newProduct = productService.createProduct(product);
       return ResponseEntity.status(HttpStatus.CREATED).body(newProduct);
    }

    //Elimina todos los Productos
    @RequestMapping(value = "/erase", method = RequestMethod.DELETE)
    @ResponseStatus(HttpStatus.OK)
    public void deleteAllProducts() {
        productService.deleteAllProducts();
    }

    //Elimina productos por ID
    @RequestMapping(value = "/deleteProduct/{id}", method = RequestMethod.DELETE)
    @ResponseStatus(HttpStatus.OK)
    public void deleteProductById(@PathVariable("id") Long id) {
        productService.deleteProductById(id);
    }

    //Trae todos los Productos
    @RequestMapping(value = "/allProducts", method = RequestMethod.GET)
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> list = productService.getAllProducts();
        return ResponseEntity.status(HttpStatus.OK).body(list);

    }

    //Busca Productos por Id
    @RequestMapping(value = "/product/{id}", method = RequestMethod.GET)
    public ResponseEntity<Product> getProductById(@PathVariable("id") Long id) {
        Product product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    //Compara Productos
    @RequestMapping(value = "/compareProducts/{id1}/{id2}", method = RequestMethod.GET)
    public ResponseEntity<Map<String, Object>> compareProduct(@PathVariable("id1") Long id1, @PathVariable("id2") Long id2) {
        Map<String, Object> products = productService.compareProducts(id1,id2);
        return ResponseEntity.ok(products);
    }


}
