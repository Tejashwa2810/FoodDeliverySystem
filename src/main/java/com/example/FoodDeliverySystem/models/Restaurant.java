package com.example.FoodDeliverySystem.models;

import java.util.UUID;

public class Restaurant {
    private String id;
    private String name;
    private MenuItems menuItems;
    private String location;

    public Restaurant(String name, String location) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.location = location;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MenuItems getMenu() {
        return menuItems;
    }

    public void updateMenu(MenuItems menuItems) {
        this.menuItems = menuItems;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
