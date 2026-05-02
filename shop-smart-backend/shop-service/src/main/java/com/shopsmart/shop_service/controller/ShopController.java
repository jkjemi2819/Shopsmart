package com.shopsmart.shop_service.controller;

import com.shopsmart.shop_service.model.Shop;
import com.shopsmart.shop_service.service.ShopService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/shops")
public class ShopController {

    @Autowired
    private ShopService service;

    // ✅ CREATE SHOP
    @PostMapping
    public Shop create(@Valid @RequestBody Shop shop){
        return service.create(shop);
    }

    // ✅ GET ALL SHOPS
    @GetMapping
    public List<Shop> getAll(){
        return service.getAll();
    }

    // ✅ GET SHOP BY ID
    @GetMapping("/{id}")
    public Shop getById(@PathVariable Long id){
        return service.getById(id);
    }

    // ✅ GET SHOPS BY OWNER
    @GetMapping("/owner/{ownerId}")
    public List<Shop> getByOwner(@PathVariable Long ownerId){
        return service.getByOwner(ownerId);
    }

    // ✅ UPDATE SHOP
    @PutMapping("/{id}")
    public Map<String, String> update(@PathVariable Long id,
                                      @RequestBody Shop shop){

        service.update(id, shop);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Shop updated successfully");

        return response;
    }

    // ✅ DELETE SHOP
    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Long id){

        service.delete(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Shop deleted successfully");

        return response;
    }
}