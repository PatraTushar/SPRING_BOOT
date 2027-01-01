package springUsingAnnotation.Example4;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PaymentConfig {

    @Bean("paymentService")
    public UpiPayment upiPayment() {
        return new UpiPayment();
    }

    @Bean("paymentService")
    public CardPayment cardPayment() {
        return new CardPayment();
    }
}