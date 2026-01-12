package com.example.FoodDeliverySystem.models;

import java.util.UUID;

public class Order {
    private String id;
    private Restaurant restaurant;
    private Cart cart;
    private Payment payment;
    private OrderState status;

    public Order(Restaurant restaurant, Cart cart, Payment payment) {
        this.id = UUID.randomUUID().toString();
        this.restaurant = restaurant;
        this.cart = cart;
        this.payment = payment;
        orderCreated();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public void orderCreated() {
        this.status = OrderState.Created;
    }
    public void orderConfirmed() {
        this.status = OrderState.Confirmed;
    }
    public void orderPreparing() {
        this.status = OrderState.Preparing;
    }
    public void orderPickedUp() {
        this.status = OrderState.PickedUp;
    }
    public void orderDelivered() {
        this.status = OrderState.Delivered;
    }
    public void orderCancelled() {
        this.status = OrderState.Cancelled;
    }
}
