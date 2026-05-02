package com.shopsmart.shop_service.repository;

import com.shopsmart.shop_service.model.LoyaltyRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoyaltyRuleRepository extends JpaRepository<LoyaltyRule, Long> {

    LoyaltyRule findByShopId(Long shopId);
}