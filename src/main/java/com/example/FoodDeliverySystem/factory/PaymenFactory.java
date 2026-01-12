package com.example.FoodDeliverySystem.factory;

public class PaymenFactory{

    public static PaymentMethod getPaymentMethod(String type){
        return switch (type){
            case "Card" -> new CardPayment();
            case "Upi" -> new UpiPayment();
            default -> throw new IllegalArgumentException("Invalid type");
        };
    }

}
