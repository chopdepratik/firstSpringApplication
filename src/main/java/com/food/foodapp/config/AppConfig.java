package com.food.foodapp.config;

import com.food.foodapp.delivery.DeliveryPartner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public DeliveryPartner deliveryPartner() {
        return new DeliveryPartner("Swiggy Partner");
    }
}
