package com.example.FoodDeliverySystem.models;

import java.util.UUID;

public class Payment {
    private String id;
    private String paymentMode;
    private int amount;
    private boolean isSuccess;

    public Payment(String paymentMode, int amount, boolean isSuccess) {
        this.id = UUID.randomUUID().toString();
        this.paymentMode = paymentMode;
        this.amount = amount;
        this.isSuccess = isSuccess;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public boolean isSuccess() {
        return isSuccess;
    }

    public void setSuccess(boolean success) {
        isSuccess = success;
    }
}
