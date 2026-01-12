package com.example.FoodDeliverySystem.services;

import com.example.FoodDeliverySystem.factory.PaymenFactory;
import com.example.FoodDeliverySystem.factory.PaymentMethod;
import com.example.FoodDeliverySystem.models.Payment;

public class PaymentService {
    private PaymenFactory paymenFactory;
    private PaymentMethod paymentMethod;

    public PaymentService(PaymenFactory paymenFactory, PaymentMethod paymentMethod) {
        this.paymenFactory = paymenFactory;
        this.paymentMethod = paymentMethod;
    }

    public Payment payOrder(String type, int amount){
        PaymentMethod method = PaymenFactory.getPaymentMethod(type);
        method.pay(amount);
        return new Payment(type, amount, true);
    }
}
