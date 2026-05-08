package com.shopsmart.offer_service.service;

import com.shopsmart.offer_service.model.Offer;
import com.shopsmart.offer_service.repository.OfferRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class OfferService {

    @Autowired
    private OfferRepository repo;

    @Autowired
    private RestTemplate restTemplate;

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

    // 🔥 NEW: SMART OFFER BASED ON USER BEHAVIOR
    public Offer getPersonalizedOffer(Long userId, Long shopId) {

        try {
            // 🔥 Call ORDER SERVICE to get user orders
            String url = "http://ORDER-SERVICE/orders/user/" + userId;

            List<Map<String, Object>> orders =
                    restTemplate.getForObject(url, List.class);

            if (orders == null || orders.isEmpty()) {
                return getDefaultOffer(shopId);
            }

            // 🔥 Simple logic: frequent buyer → higher discount
            int totalOrders = orders.size();

            int discount;

            if (totalOrders > 5) {
                discount = 25; // GOLD user
            } else if (totalOrders > 2) {
                discount = 20; // SILVER
            } else {
                discount = 10; // NORMAL
            }

            Offer smartOffer = new Offer();
            smartOffer.setTitle("Personalized Offer");
            smartOffer.setDescription("Special discount for you");
            smartOffer.setDiscount(discount);
            smartOffer.setShopId(shopId);

            return smartOffer;

        } catch (Exception e) {
            return getDefaultOffer(shopId);
        }
    }

    // 🔥 DEFAULT FALLBACK OFFER
    private Offer getDefaultOffer(Long shopId) {

        List<Offer> offers = repo.findByShopId(shopId);

        if (offers == null || offers.isEmpty()) {
            Offer fallback = new Offer();
            fallback.setTitle("Default Offer");
            fallback.setDescription("5% discount");
            fallback.setDiscount(5);
            fallback.setShopId(shopId);
            return fallback;
        }

        return offers.get(0);
    }

    // ✅ DELETE OFFER
    public void deleteOffer(Long id){
        repo.deleteById(id);
    }
}