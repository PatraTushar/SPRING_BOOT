package springUsingAnnotation.Example8;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {

    public static void main(String[] args) {

        // Step 1: Create Spring IoC container.
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Step 2: Get OrderService bean from the container.
        OrderService orderService = context.getBean(OrderService.class);

        // Step 3: Call the method.
        orderService.placeOrder();

        // Step 4: Close the container.
        ((AnnotationConfigApplicationContext) context).close();
    }
}