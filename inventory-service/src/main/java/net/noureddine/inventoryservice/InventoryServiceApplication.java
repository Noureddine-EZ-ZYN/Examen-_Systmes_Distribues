package net.noureddine.inventoryservice;

import net.noureddine.inventoryservice.entities.Category;
import net.noureddine.inventoryservice.entities.Product;
import net.noureddine.inventoryservice.enums.ProductStatus;
import net.noureddine.inventoryservice.repository.CategoryRepository;
import net.noureddine.inventoryservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(
            CategoryRepository categoryRepository,
            ProductRepository productRepository) {

        return args -> {

            // Création des catégories
            Category computer = categoryRepository.save(
                    Category.builder()
                            .name("Computer")
                            .description("Ordinateurs et accessoires informatiques")
                            .build()
            );

            Category printer = categoryRepository.save(
                    Category.builder()
                            .name("Printer")
                            .description("Imprimantes et équipements d'impression")
                            .build()
            );

            Category smartphone = categoryRepository.save(
                    Category.builder()
                            .name("Smartphone")
                            .description("Téléphones mobiles et accessoires")
                            .build()
            );

            // Création des produits avec leurs catégories
            productRepository.save(
                    Product.builder()
                            .name("HP Printer")
                            .price(1200.0)
                            .quantity(12)
                            .productStatus(ProductStatus.Abandon)
                            .category(printer)
                            .build()
            );

            productRepository.save(
                    Product.builder()
                            .name("HP Computer")
                            .price(3400.0)
                            .quantity(14)
                            .productStatus(ProductStatus.Abandon)
                            .category(computer)
                            .build()
            );

            productRepository.save(
                    Product.builder()
                            .name("Samsung Galaxy")
                            .price(1400.0)
                            .quantity(14)
                            .productStatus(ProductStatus.Abandon)
                            .category(smartphone)
                            .build()
            );
        };
    }

}
