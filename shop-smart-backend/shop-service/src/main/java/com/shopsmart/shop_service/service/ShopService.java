package com.shopsmart.shop_service.service;

import com.shopsmart.shop_service.client.UserClient;
import com.shopsmart.shop_service.model.Shop;
import com.shopsmart.shop_service.repository.ShopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShopService {

    @Autowired
    private ShopRepository repo;

    @Autowired
    private UserClient userClient;

    // ✅ CREATE SHOP (VALIDATE OWNER USING FEIGN)
    public Shop create(Shop shop){

        try {
            userClient.getUserById(shop.getOwnerId());
        } catch (Exception e){
            throw new RuntimeException("Invalid ownerId. User not found");
        }

        return repo.save(shop);
    }

    // ✅ GET ALL
    public List<Shop> getAll(){
        return repo.findAll();
    }

    // ✅ GET BY ID
    public Shop getById(Long id){
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Shop not found"));
    }

    // ✅ GET BY OWNER
    public List<Shop> getByOwner(Long ownerId){
        return repo.findByOwnerId(ownerId);
    }

    // ✅ UPDATE
    public Shop update(Long id, Shop updated){

        Shop shop = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Shop not found"));

        shop.setName(updated.getName());
        shop.setLocation(updated.getLocation());

        return repo.save(shop);
    }

    // ✅ DELETE
    public void delete(Long id){

        Shop shop = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Shop not found"));

        repo.delete(shop);
    }
}