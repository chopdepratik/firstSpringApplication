package com.food.foodapp;

import com.food.foodapp.delivery.DeliveryPartner;
import com.food.foodapp.order.Order;
import com.food.foodapp.restaurant.Restaurant;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ImportResource;

@SpringBootApplication
@ImportResource("classpath:applicationContext.xml")
public class FoodappApplication {

    public static void main(String[] args) {

        ApplicationContext context =
                SpringApplication.run(FoodappApplication.class, args);

        Order order = context.getBean(Order.class);
        Restaurant restaurant = context.getBean(Restaurant.class);
        DeliveryPartner partner = context.getBean(DeliveryPartner.class);

        order.placeOrder();
        restaurant.acceptOrder();
        partner.deliverOrder();
    }
}
