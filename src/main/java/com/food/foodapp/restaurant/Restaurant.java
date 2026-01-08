package com.food.foodapp.restaurant;

import org.springframework.stereotype.Component;

@Component
public class Restaurant {
    public void acceptOrder() {
        System.out.println("Restaurant accepted the order");
    }
}
