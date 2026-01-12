package com.example.FoodDeliverySystem.strategy;

public class MorningGstCalc implements Pricing{

    @Override
    public int totalGSTPrice(int totalPrice){
        return totalPrice+20;
    }
}
