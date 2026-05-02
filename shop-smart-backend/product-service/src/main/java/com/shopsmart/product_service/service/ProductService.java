package com.shopsmart.product_service.service;

import com.shopsmart.product_service.client.ShopClient;
import com.shopsmart.product_service.model.Product;
import com.shopsmart.product_service.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    @Autowired
    private ShopClient shopClient;

    // ✅ CREATE PRODUCT (VALIDATE SHOP)
    public Product create(Product product){

        try {
            shopClient.getShopById(product.getShopId());
        } catch (Exception e){
            throw new RuntimeException("Invalid shopId. Shop not found");
        }

        return repo.save(product);
    }

    // ✅ GET ALL
    public List<Product> getAll(){
        return repo.findAll();
    }

    // ✅ GET BY ID
    public Product getById(Long id){
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // ✅ GET BY SHOP
    public List<Product> getByShop(Long shopId){
        return repo.findByShopId(shopId);
    }

    // ✅ UPDATE
    public Product update(Long id, Product updated){

        Product product = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setName(updated.getName());
        product.setPrice(updated.getPrice());
        product.setCategory(updated.getCategory());

        return repo.save(product);
    }

    // ✅ DELETE
    public void delete(Long id){

        Product product = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        repo.delete(product);
    }
}