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


// Note: "When multiple beans of the same type are available in the IoC container, Spring checks whether the field name matches any bean name.
// If a matching bean name is found, Spring injects that bean; otherwise, it throws a NoUniqueBeanDefinitionException.
// We can also resolve this ambiguity by using @Primary or @Qualifier."



// Note:
//"When we don't explicitly specify a bean name in the @Component annotation, Spring uses the class name with its first letter converted to lowercase as the default bean name.
// Similarly, when we don't explicitly specify a bean name in the @Bean annotation, Spring uses the method name as the default bean name."
