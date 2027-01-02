package springUsingAnnotation.Injection;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import springUsingAnnotation.Injection.DeliveryImplementation.DeliveryService;
import springUsingAnnotation.Injection.DeliveryImplementation.ExpressDelivery;
import springUsingAnnotation.Injection.DeliveryImplementation.StandardDelivery;
import springUsingAnnotation.Injection.NotificationImplementation.EmailNotification;
import springUsingAnnotation.Injection.NotificationImplementation.NotificationService;
import springUsingAnnotation.Injection.NotificationImplementation.SmsNotification;
import springUsingAnnotation.Injection.PaymentImplementation.CardPayment;
import springUsingAnnotation.Injection.PaymentImplementation.PaymentService;
import springUsingAnnotation.Injection.PaymentImplementation.UpiPayment;

@Configuration
@ComponentScan(basePackages = "springUsingAnnotation.Injection")
public class SpringBeanConfiguration {

    @Bean("upiPayment")
    public PaymentService upiPayment() {
        return new UpiPayment();
    }

    @Bean("cardPayment")
    public PaymentService cardPayment() {
        return new CardPayment();
    }


    @Bean("expressDelivery")
    public DeliveryService expressDelivery() {
        return new ExpressDelivery();
    }

    @Bean("standardDelivery")
    public DeliveryService standardDelivery() {
        return new StandardDelivery();
    }


    @Bean("emailNotification")
    public NotificationService emailNotification() {
        return new EmailNotification();
    }

    @Bean("smsNotification")
    public NotificationService smsNotification() {
        return new SmsNotification();
    }
}