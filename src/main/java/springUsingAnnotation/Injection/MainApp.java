package springUsingAnnotation.Injection;



import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import springUsingAnnotation.Injection.OrderService;
import springUsingAnnotation.Injection.SpringBeanConfiguration;

public class MainApp {

    public static void main(String[] args) {

        // STEP 1: Create Spring IoC container.
        // Spring processes SpringBeanConfiguration.

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringBeanConfiguration.class);


        // STEP 2: Spring processes @Configuration and @Bean.
        // It registers six bean definitions.
        //
        // upiPayment, cardPayment
        // expressDelivery, standardDelivery
        // emailNotification, smsNotification


        // STEP 3: Spring processes @ComponentScan.
        // It discovers OrderService and registers its bean definition.


        // STEP 4: Spring creates the OrderService bean.
        //
        // Constructor Injection:
        // Finds two PaymentService beans.
        // @Qualifier("upiPayment") selects UpiPayment.
        //
        // Setter Injection:
        // Finds two DeliveryService beans.
        // @Qualifier("expressDelivery") selects ExpressDelivery.
        //
        // Field Injection:
        // Finds two NotificationService beans.
        // @Qualifier("emailNotification") selects EmailNotification.
        //
        // After dependency injection, OrderService is ready.


        // STEP 5: Retrieve OrderService bean.

        OrderService orderService =
                context.getBean(OrderService.class);


        // STEP 6: Execute business method.

        orderService.placeOrder();


        // STEP 7: Close container.

        context.close();
    }
}