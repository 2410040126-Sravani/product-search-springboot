
package com.example.controller;

import com.example.entity.Product;
import com.example.repository.ProductRepository;
import com.example.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @Autowired
    private ProductRepository repository;

    // Insert sample data
    @PostMapping("/add")
    public String addProducts() {
        repository.save(new Product("Laptop", "Electronics", 50000));
        repository.save(new Product("Phone", "Electronics", 20000));
        repository.save(new Product("Shoes", "Fashion", 3000));
        repository.save(new Product("Watch", "Fashion", 5000));
        return "Products Added!";
    }

    // a. Category search
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return service.getByCategory(category);
    }

    // b. Price range
    @GetMapping("/filter")
    public List<Product> getByRange(@RequestParam double min,
                                   @RequestParam double max) {
        return service.getByPriceRange(min, max);
    }

    // c. Sorted
    @GetMapping("/sorted")
    public List<Product> getSorted() {
        return service.getSortedProducts();
    }

    // d. Expensive
    @GetMapping("/expensive/{price}")
    public List<Product> getExpensive(@PathVariable double price) {
        return service.getExpensiveProducts(price);
    }
}