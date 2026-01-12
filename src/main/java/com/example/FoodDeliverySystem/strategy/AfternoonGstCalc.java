package com.example.FoodDeliverySystem.strategy;

public class AfternoonGstCalc implements Pricing{

    @Override
    public int totalGSTPrice(int totalPrice){
        return totalPrice+10;
    }
}
