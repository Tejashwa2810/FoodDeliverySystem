package com.example.FoodDeliverySystem.services;

import com.example.FoodDeliverySystem.models.*;

import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private CartService cartService;
    private List<Order> orderList = new ArrayList<>();
    private PaymentService paymentService;
    private RestaurantService restaurantService;

    public OrderService(CartService cartService, PaymentService paymentService, RestaurantService restaurantService){
        this.cartService = cartService;
        this.paymentService = paymentService;
        this.restaurantService = restaurantService;
    }

    public Order createOrder(Restaurant restaurant, Cart cart, Payment payment){

        Order newOrder = new Order(restaurant, cart, payment);

        orderList.add(newOrder);
        return newOrder;
    }

    public Order order(User user, Restaurant restaurant, String paymentType){
        Cart cart = cartService.cartByUser(user);
        int totalAmount = cartService.getUserCartTotal(user, "Evening");
        Payment payment = paymentService.payOrder(paymentType, totalAmount);

        Order order = createOrder(restaurant, cart, payment);

        restaurantService.prepareOrder(order);

        return order;
    }
}
