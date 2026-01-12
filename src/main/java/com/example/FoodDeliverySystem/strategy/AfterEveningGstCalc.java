package com.example.FoodDeliverySystem.strategy;

public class AfterEveningGstCalc implements Pricing{

    @Override
    public int totalGSTPrice(int totalPrice){
        return totalPrice+50;
    }
}
