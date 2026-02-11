package com.hackerrank.sample;
import com.hackerrank.sample.model.Product;
import com.hackerrank.sample.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(ProductRepository repository) {
        return args -> {

            if (repository.count() == 0) {

                repository.save(new Product(
                        "Notebook Lenovo",
                        "https://lidernotebooks.com.ar/wp-content/uploads/2020/11/Lenovo-Thinkbook-C-i5-3.jpg",
                        "Notebook para desarrollo",
                        1200.0,
                        4.5,
                        "16GB RAM, 512GB SSD, i7"
                ));

                repository.save(new Product(
                        "Mouse Logitech",
                        "https://support.microsoft.com/images/es-es/e8384959-ad1a-1b95-762b-2861496b886e",
                        "Mouse inalámbrico",
                        25.0,
                        4.2,
                        "Inalámbrico, USB, 1600 DPI"
                ));

                System.out.println("✅ Datos de prueba cargados en la base");
            }
        };
    }
}
