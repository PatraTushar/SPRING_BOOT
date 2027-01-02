package springUsingAnnotation.Example6;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        // STEP 1: JVM starts executing the main() method.

        // STEP 2: Spring IoC container is created.
        // AppConfig.class is passed to the container.

        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        // STEP 3: Spring reads the AppConfig configuration class.

        // STEP 4: @ComponentScan instructs Spring to scan
        // the specified package.

        // STEP 5: Spring identifies classes annotated with @Component.

        // STEP 6: Spring registers bean definitions in the IoC container.
        // creditCard -> CreditCardPayment
        // upi -> UpiPayment
        // orderService -> OrderService

        // STEP 7: Spring creates the required bean objects.
        // CreditCardPayment and UpiPayment objects are created.

        // STEP 8: Spring starts creating the OrderService object.

        // STEP 9: Spring encounters @Autowired on the payment field.

        // STEP 10: Spring processes @Qualifier("upi") and
        // identifies the required bean named "upi".

        // STEP 11: Spring injects the UpiPayment object directly
        // into the payment field of OrderService.

        // STEP 12: OrderService bean creation and initialization complete.

        // STEP 13: We retrieve the OrderService bean from the container.

        OrderService service = context.getBean(OrderService.class);

        // STEP 14: We call the placeOrder() method.

        service.placeOrder();

        // STEP 15: makePayment() of UpiPayment executes.
    }
}