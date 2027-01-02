package springUsingAnnotation.Example1;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {



    public static void main(String[] args) {

        // Step 1: Create the Spring IoC Container using AnnotationConfigApplicationContext.
        // Step 2: Pass AppConfig.class so Spring knows where the bean definitions are available.
        // Step 3: Spring reads the @Configuration annotation from AppConfig.
        // Step 4: Spring executes the @Bean methods and creates FoodService and PaymentService objects.
        // Step 5: Spring stores both objects inside the IoC Container as Spring Beans.
        // Bean names will be foodService and paymentService (method names by default).

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);


        // Step 6: Retrieve the FoodService bean from the IoC Container using its bean name.
        // Step 7: Spring returns the already-created FoodService object.

        FoodService food = (FoodService) context.getBean("foodService");


        // Step 8: Retrieve the PaymentService bean from the IoC Container using its class.
        // Step 9: Spring identifies the bean by its type and returns the PaymentService object.

        PaymentService payment = context.getBean(PaymentService.class);


        // Step 10: Call the orderFood() method using the FoodService object.

        food.orderFood();


        // Step 11: Call the makePayment() method using the PaymentService object.

        payment.makePayment();


        // Step 12: Close the Spring IoC Container and release its resources.

        context.close();
    }
}



// Q:  understanding @configuration and @bean annotations