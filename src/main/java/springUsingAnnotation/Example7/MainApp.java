package springUsingAnnotation.Example7;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {

    public static void main(String[] args) {

        // STEP 1: Creates the Spring IoC container.
        // Spring reads SpringBeanConfiguration.

        // STEP 2: Spring processes @Configuration and @ComponentScan.

        // STEP 3: Spring registers the discovered component beans.

        // STEP 4: Spring executes the @Bean methods and registers
        // bawarchi and pistaHouse beans.

        // STEP 5: Spring creates the singleton beans and performs
        // dependency injection.

        ApplicationContext container =
                new AnnotationConfigApplicationContext(SpringBeanConfiguration.class);

        // STEP 12: Retrieves the already-created OrderService bean
        // from the IoC container.
        OrderService order =
                (OrderService) container.getBean("orderService");

        // STEP 13: Retrieves the injected Bawarchi Restaurant object.
        Restaurant r = order.getRestaurant();

        // STEP 14: Prints the restaurant name.
        System.out.println(r.getRestaurantName());
    }
}


// Q: How can we inject a specific bean into a class using @Autowired and @Qualifier
// when multiple beans of the same type are available in the Spring IoC container?