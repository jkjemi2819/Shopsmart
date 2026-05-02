package com.shopsmart.offer_service.service;

import com.shopsmart.offer_service.model.Offer;
import com.shopsmart.offer_service.repository.OfferRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OfferService {

    @Autowired
    private OfferRepository repo;

    // ✅ CREATE OFFER
    public Offer createOffer(Offer offer){
        return repo.save(offer);
    }

    // ✅ GET ALL OFFERS
    public List<Offer> getAllOffers(){
        return repo.findAll();
    }

    // ✅ GET OFFERS BY SHOP
    public List<Offer> getOffersByShop(Long shopId){
        return repo.findByShopId(shopId);
    }

    // ✅ GET OFFER BY ID
    public Offer getOfferById(Long id){
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Offer not found"));
    }

    // ✅ DELETE OFFER
    public void deleteOffer(Long id){
        repo.deleteById(id);
    }
}