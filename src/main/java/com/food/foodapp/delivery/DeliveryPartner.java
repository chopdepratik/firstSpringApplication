package com.food.foodapp.delivery;

public class DeliveryPartner {

    private String name;

    public DeliveryPartner(String name) {
        this.name = name;
    }

    public void deliverOrder() {
        System.out.println("Delivery partner is delivering");
    }
}