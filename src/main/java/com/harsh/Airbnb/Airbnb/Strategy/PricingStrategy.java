package com.harsh.Airbnb.Airbnb.Strategy;

import com.harsh.Airbnb.Airbnb.Entities.InventoryEntity;

import java.math.BigDecimal;
public interface PricingStrategy {

    BigDecimal calculatePrice(InventoryEntity inventory);
}
