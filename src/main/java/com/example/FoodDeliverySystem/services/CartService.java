package com.example.FoodDeliverySystem.services;

import com.example.FoodDeliverySystem.models.Cart;
import com.example.FoodDeliverySystem.models.Item;
import com.example.FoodDeliverySystem.models.User;
import com.example.FoodDeliverySystem.strategy.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CartService {
    private List<Cart> cartList = new ArrayList<>();
    private PricingStrategy pricingStrategy;
    private Pricing pricing;

    public CartService(PricingStrategy pricingStrategy, Pricing pricing){
        this.pricingStrategy = pricingStrategy;
        this.pricing = pricing;
    }

    public Cart createCart(User user){
        Cart newCart = new Cart(user, null);
        cartList.add(newCart);
        return newCart;
    }

    public List<Cart> getAllCarts(){
        return cartList;
    }

    public Cart cartByUser(User user){
        for(Cart cart : cartList){
            if(cart.getUser().equals(user)){
                return cart;
            }
        }
        return null;
    }

    public void addToCart(User user, Item item){
        Cart cart = cartByUser(user);
        if(cart == null){
            cart = createCart(user);
        }

        Map<Item, Integer> items = cart.getItemAndQty();

        if(items.containsKey(item)){
            items.put(item, items.getOrDefault(item, 0) + 1);
        }
    }

    public void removeFromCart(User user, Item item){
        Cart cart = cartByUser(user);

        if(cart == null){
            throw new RuntimeException("First add items");
        }

        Map<Item, Integer> items = cart.getItemAndQty();

        if(items.containsKey(item)){
            if(items.get(item)>0){
                items.put(item, items.get(item)-1);
                if(items.get(item)==0){
                    items.remove(item);
                }
            }
        }else{
            throw new RuntimeException("No such item exists");
        }
    }

    public int getUserCartTotal(User user, String currTime){
        Cart cart = cartByUser(user);

        int totalAmount = 0;

        for(Map.Entry<Item, Integer> entry : cart.getItemAndQty().entrySet()){
            totalAmount += (int) (entry.getKey().getPrice() * entry.getValue());
        }

        String time = currTime;

        switch (time) {
            case "Morning" -> pricing = new MorningGstCalc();
            case "Afternoon" -> pricing = new AfternoonGstCalc();
            case "Evening" -> pricing = new AfterEveningGstCalc();
            default -> throw new IllegalArgumentException("Invalid time");
        }

        PricingStrategy pricingStrategy = new PricingStrategy(pricing);
        int finalAmount = pricingStrategy.calculatePrice(totalAmount);

        return finalAmount;
    }
}
