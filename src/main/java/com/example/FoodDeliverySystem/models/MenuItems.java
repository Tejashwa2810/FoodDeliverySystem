package com.example.FoodDeliverySystem.models;

import java.util.List;
import java.util.UUID;

public class MenuItems {
    private String id;
    private List<Item> itemList;

    public MenuItems(List<Item> itemList) {
        this.id = UUID.randomUUID().toString();
        this.itemList = itemList;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Item> getItemList() {
        return itemList;
    }

    public void setItemList(List<Item> itemList) {
        this.itemList = itemList;
    }
}
