package com.example.FoodDeliverySystem.services;

import com.example.FoodDeliverySystem.models.MenuItems;
import com.example.FoodDeliverySystem.models.Order;
import com.example.FoodDeliverySystem.models.Restaurant;

import java.util.ArrayList;
import java.util.List;

public class RestaurantService {
    private List<Restaurant> restaurantList = new ArrayList<>();
    private Order order;

    public RestaurantService(Order order){
        this.order = order;
    }

    public void createRestaurant(Restaurant restaurant){
        restaurantList.add(restaurant);
    }

    public List<Restaurant> getAll(){
        return restaurantList;
    }

    public MenuItems getRestaurantMenu(Restaurant restaurant){
        for (Restaurant res : restaurantList){
            if(res.getId().equals(restaurant.getId())){
                return res.getMenu();
            }
        }
        return null;
    }

    public void prepareOrder(Order order){
        order.orderConfirmed();
        order.orderPreparing();

        order.orderPickedUp();
    }
}
