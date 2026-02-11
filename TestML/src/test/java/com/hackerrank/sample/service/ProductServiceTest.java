package com.hackerrank.sample.service;

import com.hackerrank.sample.model.Product;
import com.hackerrank.sample.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
@ActiveProfiles("test")
@Transactional // Hace rollback después de cada test
class ProductServiceTest {

    @Autowired
    private ProductService service;

    @Autowired
    private ProductRepository repository;

    @Test
    void shouldReturnInitialData() {
        List<Product> products = service.getAllProducts();
        assertFalse(products.isEmpty()); // vienen de data.sql
    }

    @Test
    void shouldCreateProduct() {
        Product p = new Product();
        p.setName("Teclado");
        p.setPrice(50);
        p.setRating(4);
        p.setDescription("Mecánico");
        p.setSpecifications("RGB");

        Product saved = service.createProduct(p);

        assertNotNull(saved.getId());
        assertEquals("Teclado", saved.getName());
    }

    @Test
    void shouldGetAllProduct() {
        Product existing = service.getProductById(Long.valueOf(1));
        assertTrue(repository.existsById(existing.getId()));
    }

    @Test
    void shouldCompareTwoProductsCorrectly() {

        // Creamos productos reales en la DB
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

        // Act
        Map<String, Object> result = service.compareProducts(p1.getId(), p2.getId());

        // Assert
        assertNotNull(result);
        assertEquals(p1.getId(), ((Product) result.get("product1")).getId());
        assertEquals(p2.getId(), ((Product) result.get("product2")).getId());
        assertEquals(false, result.get("samePrice"));
        assertEquals(false, result.get("sameRating"));
        assertEquals(false, result.get("sameDescription"));
    }
}