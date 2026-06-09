package com.Product.InventoryAPI.product;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {


    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        // This is a placeholder implementation. In a real application, you would fetch products from a database.
        return productService.getAllProducts();
    }


    @PostMapping
    public void  addProduct(Product product) {
        // This is a placeholder implementation. In a real application, you would save the product to a database.
        productService.addProduct(product);
    }
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return productService.getProductsByCategory(category);
    }

    @PatchMapping("/{id}/quantity")
    public void updateQuantity(@PathVariable Long id, @RequestParam Integer quantity) {
        productService.updateProductQuantity(id, quantity);
    }

    // Get one
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // Update
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,
                                 @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }

    // Delete
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

}
