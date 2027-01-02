package springUsingAnnotation.Example5;




import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {


        // STEP 1: Create Spring IoC Container.
        // Spring reads the configuration from AppConfig.class.

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // STEP 5: Retrieve the OrderService bean from the IoC container.

        OrderService orderService = context.getBean(OrderService.class);

        // STEP 6: Call placeOrder() method.

        orderService.placeOrder();
    }
}


// Q:How does Spring perform dependency injection using annotations?
// Explain the execution flow of your program using @Component, @ComponentScan, @Configuration, and @Autowired.
