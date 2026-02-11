package com.hackerrank.sample.controller;

import com.hackerrank.sample.model.Product;
import com.hackerrank.sample.service.ProductService;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProductControllerTest {

    @Autowired
    private TestRestTemplate rest;

    @Autowired
    private ProductService service;

    //Test crear productos
    @Test
    @Order(1)//sirve para forzar el orden de ejecución de los tests.
    void shouldCreateProduct() {

        Product p = new Product();
        p.setName("Notebook");
        p.setDescription("Notebook Gamer");
        p.setPrice(1500.0);
        p.setRating(4.5);
        p.setImageUrl("http://img.com/notebook.png");

        ResponseEntity<Product> response =
                rest.postForEntity("/api/product", p, Product.class);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertNotNull(response.getBody().getId());
        assertEquals("Notebook", response.getBody().getName());
    }

    //test obtener todos los productos
    @Test
    @Order(2)
    void shouldGetAllProducts() {

        ResponseEntity<Product[]> response =
                rest.getForEntity("/api/allProducts", Product[].class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().length >= 1);
    }

    //test obtener producto por Id
    @Test
    @Order(3)
    void shouldGetProductById() {

        ResponseEntity<Product[]> listResponse =
                rest.getForEntity("/api/allProducts", Product[].class);

        Long id = listResponse.getBody()[0].getId();

        ResponseEntity<Product> response =
                rest.getForEntity("/api/product/" + id, Product.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(id, response.getBody().getId());
    }

    //test eliminar producto por Id
    @Test
    @Order(4)
    void shouldDeleteProductById() {

        ResponseEntity<Product[]> listResponse =
                rest.getForEntity("/api/allProducts", Product[].class);

        Long id = listResponse.getBody()[0].getId();

        rest.delete("/api/deleteProduct/" + id);

        ResponseEntity<String> response =
                rest.getForEntity("/api/product/" + id, String.class);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    //test todos los productos
    @Test
    @Order(5)
    void shouldDeleteAllProducts() {

        rest.delete("/api/erase");

        ResponseEntity<Product[]> response =
                rest.getForEntity("/api/allProducts", Product[].class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(0, response.getBody().length);
    }

    @Test
    @Order(6)
    void shouldCompareTwoProductsCorrectly() {

        // Arrange: creamos productos reales
        Product p1 = new Product();
        p1.setName("Notebook");
        p1.setPrice(1000.0);
        p1.setRating(4.5);
        p1.setDescription("Desc1");
        p1.setSpecifications("Spec1");

        Product p2 = new Product();
        p2.setName("Mouse");
        p2.setPrice(50.0);
        p2.setRating(4.0);
        p2.setDescription("Desc2");
        p2.setSpecifications("Spec2");

        p1 = service.createProduct(p1);
        p2 = service.createProduct(p2);

        // Act: llamada HTTP real al controller
        ResponseEntity<Map> response =
                rest.getForEntity("/api/compareProducts/" + p1.getId() + "/" + p2.getId(), Map.class);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());

        Map body = response.getBody();

        assertTrue(body.containsKey("product1"));
        assertTrue(body.containsKey("product2"));
        assertTrue(body.containsKey("samePrice"));
        assertTrue(body.containsKey("sameRating"));
        assertTrue(body.containsKey("sameDescription"));
    }
}
