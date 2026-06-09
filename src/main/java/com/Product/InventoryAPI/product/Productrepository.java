package com.Product.InventoryAPI.product;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface Productrepository extends JpaRepository<Product, Long> {

    // JPA fè otomatikman — jis ekri non metòd la kòrèkteman
    List<Product> findByCategory(String category);
    List<Product> findByStatus(String status);
    List<Product> findByPriceLessThan(Double price);
    List<Product> findByQuantityLessThan(Integer quantity);
    Long countBy(); // konte tout


}
