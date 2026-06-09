package com.Product.InventoryAPI.product;


import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ProductConfiguration {


    @Bean
    CommandLineRunner commandLineRunner(Productrepository productrepository) {
        return args -> {
            Product product1 = new Product(
                    "Laptop",
                    "A high-performance laptop for work and gaming.",
                    999.99,
                    10,
                    "Available"
            );

            productrepository.saveAll(List.of(product1));

        };

    }



}
