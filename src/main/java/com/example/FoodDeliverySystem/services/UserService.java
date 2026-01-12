package com.example.FoodDeliverySystem.services;

import com.example.FoodDeliverySystem.models.*;

import java.util.ArrayList;
import java.util.List;

public class UserService {
    private List<User> userList = new ArrayList<>();
    private RestaurantService restaurantService;
    private CartService cartService;
    private OrderService orderService;

    public UserService(RestaurantService restaurantService, CartService cartService, OrderService orderService){
        this.restaurantService = restaurantService;
        this.cartService = cartService;
    }

    public void createUser(User user){
        userList.add(user);
    }

    public List<User> getAll(){
        return userList;
    }

    public List<Restaurant> getAllRestaurantsByLocation(String location){
        List<Restaurant> restaurantList = restaurantService.getAll();

        List<Restaurant> restaurantByLocation = new ArrayList<>();

        for(Restaurant restaurant : restaurantList){
            if(location.equals(restaurant.getLocation())){
                restaurantByLocation.add(restaurant);
            }
        }

        return restaurantByLocation;
    }

    public MenuItems getRestaurantMenu(Restaurant restaurant){
        return restaurantService.getRestaurantMenu(restaurant);
    }

    public void addToCart(User user, Item item){
        cartService.addToCart(user, item);
    }

    public void removeFromCart(User user, Item item){
        cartService.removeFromCart(user, item);
    }

    public Order order(User user, Restaurant restaurant, String paymentType){
        return orderService.order(user, restaurant, paymentType);
    }
}
