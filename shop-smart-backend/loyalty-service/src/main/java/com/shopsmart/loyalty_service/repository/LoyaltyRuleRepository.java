package com.shopsmart.loyalty_service.repository;

import com.shopsmart.loyalty_service.model.LoyaltyRule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LoyaltyRuleRepository extends JpaRepository<LoyaltyRule, Long> {

    Optional<LoyaltyRule> findByShopId(Long shopId);
}