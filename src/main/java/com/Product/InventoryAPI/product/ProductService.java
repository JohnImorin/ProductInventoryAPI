package com.Product.InventoryAPI.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProductService {


    private final Productrepository productrepository;




    @Autowired
    public ProductService(Productrepository productrepository) {
        this.productrepository = productrepository;
    }

    public List<Product> getAllProducts() {
        // This is a placeholder implementation. In a real application, you would fetch products from a database.
        return productrepository.findAll();
    }


    public void  addProduct(Product product) {
        System.out.println("Adding product: " + product.getName());
    }

    public List<Product> getProductsByCategory(String category) {
        return  productrepository.findByCategory(category);
    }

    public void updateProductQuantity(Long id, Integer newQuantity) {
        Product product =  productrepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setQuantity(newQuantity);
        productrepository.save(product);
    }


    // Get one by ID
    public Product getProductById(Long id) {
        return productrepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // Update product
    public Product updateProduct(Long id, Product updatedProduct) {
        Product existing = productrepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        existing.setName(updatedProduct.getName());
        existing.setCategory(updatedProduct.getCategory());
        existing.setPrice(updatedProduct.getPrice());
        existing.setQuantity(updatedProduct.getQuantity());
        existing.setStatus(updatedProduct.getStatus());

        return productrepository.save(existing);
    }

    // Delete
    public void deleteProduct(Long id) {
        productrepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        productrepository.deleteById(id);
    }
}
