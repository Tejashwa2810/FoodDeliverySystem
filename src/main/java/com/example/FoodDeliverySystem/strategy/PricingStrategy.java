package com.example.FoodDeliverySystem.strategy;

public class PricingStrategy {

    private final Pricing pricing;

    public PricingStrategy(Pricing pricing) {
        this.pricing = pricing;
    }

    public int calculatePrice(int totalAmount) {
        return pricing.totalGSTPrice(totalAmount);
    }
}
