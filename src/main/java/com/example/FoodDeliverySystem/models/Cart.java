package com.example.FoodDeliverySystem.models;

import java.util.Map;

public class Cart {
    private int id;
    private User user;
    private Map<Item, Integer> itemAndQty;

    public Cart(User user, Map<Item, Integer> itemAndQty) {
        this.user = user;
        this.itemAndQty = itemAndQty;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Map<Item, Integer> getItemAndQty() {
        return itemAndQty;
    }

    public void setItemAndQty(Map<Item, Integer> itemAndQty) {
        this.itemAndQty = itemAndQty;
    }
}
