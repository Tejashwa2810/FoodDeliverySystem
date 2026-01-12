package com.example.FoodDeliverySystem.factory;

public class UpiPayment implements PaymentMethod {

    @Override
    public void pay(int amount){
        System.out.println("Amount paid by Upi");
    }
}
