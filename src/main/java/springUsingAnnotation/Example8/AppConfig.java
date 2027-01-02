package springUsingAnnotation.Example8;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Configuration
@ComponentScan("springUsingAnnotation.Example8")
public class AppConfig {

    @Bean
    @Primary
    public DeliveryService bikeDelivery() {
        return new DeliveryService("Bike");
    }

    @Bean
    public DeliveryService carDelivery() {
        return new DeliveryService("Car");
    }
}