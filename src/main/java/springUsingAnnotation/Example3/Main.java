package springUsingAnnotation.Example3;


import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Main {

    // Q. What happens when two @Component classes have the same bean ID in Spring?
    //Answer:
    //If two @Component classes have the same bean ID, Spring detects a conflict during component scanning
    // and throws a ConflictingBeanDefinitionException because two different classes are trying to register
    // beans with the same name.

    public static void main(String[] args) {

        // Step 1: Create the Spring IoC container.
        // Step 2: Spring scans the Example1 package.
        // Step 3: Spring finds UpiPayment.
        // Step 4: Spring registers UpiPayment with bean ID "paymentService".
        // Step 5: Spring finds CardPayment.
        // Step 6: Spring also tries to register CardPayment with bean ID "paymentService".
        // Step 7: Spring detects that the bean ID already exists.
        // Step 8: Bean overriding is disabled by default.
        // Step 9: Spring throws BeanDefinitionOverrideException.
        // Step 10: Application context initialization fails.

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        CardPayment cp=(CardPayment)context.getBean("paymentService");
        cp.pay();

        context.close();
    }
}