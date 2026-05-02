package com.shopsmart.offer_service.repository;

import com.shopsmart.offer_service.model.Offer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OfferRepository extends JpaRepository<Offer, Long> {

    // Get all offers for a specific shop
    List<Offer> findByShopId(Long shopId);
}