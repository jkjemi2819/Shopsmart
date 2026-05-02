package com.shopsmart.product_service.controller;

import com.shopsmart.product_service.model.Product;
import com.shopsmart.product_service.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    // ✅ CREATE
    @PostMapping
    public Product create(@Valid @RequestBody Product product){
        return service.create(product);
    }

    // ✅ GET ALL
    @GetMapping
    public List<Product> getAll(){
        return service.getAll();
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id){
        return service.getById(id);
    }

    // ✅ GET BY SHOP
    @GetMapping("/shop/{shopId}")
    public List<Product> getByShop(@PathVariable Long shopId){
        return service.getByShop(shopId);
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public Map<String, String> update(@PathVariable Long id,
                                      @RequestBody Product product){

        service.update(id, product);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Product updated successfully");

        return response;
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Long id){

        service.delete(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Product deleted successfully");

        return response;
    }
}