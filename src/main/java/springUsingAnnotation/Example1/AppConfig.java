package springUsingAnnotation.Example1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public FoodService foodService() {
        return new FoodService();
    }

    @Bean
    public PaymentService paymentService() {
        return new PaymentService();
    }
}