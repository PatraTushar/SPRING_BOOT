package springUsingAnnotation.Example4;


import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    // **Q. What happens if two `@Bean` methods have the same bean name in Spring?**
    //If two `@Bean` methods have the same bean name, a bean definition conflict occurs
    //- If bean definition overriding is enabled, the second bean definition can replace the first one.
    //- If bean definition overriding is disabled, Spring throws a bean definition conflict exception during application context initialization.

    //**Note:**
    //- In standard Spring Framework's `AnnotationConfigApplicationContext`, bean definition overriding is enabled by default.
    //- In Spring Boot, bean definition overriding is disabled by default.

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(PaymentConfig.class);

        UpiPayment upi = (UpiPayment) context.getBean("paymentService");

        upi.pay();

        context.close();
    }
}

/*
   Execution:

   1. Spring registers the first bean with ID "paymentService".

   2. Spring encounters the second @Bean method with the same ID.

   3. If bean definition overriding is enabled,
      the second bean definition replaces the first one.

   4. If bean definition overriding is disabled,
      Spring throws a bean definition conflict exception.

   5. By default, in a standard Spring Framework
      AnnotationConfigApplicationContext, overriding is allowed.

   6. In Spring Boot, bean definition overriding is disabled by default.
*/