package springUsingAnnotation.Example2;


import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {


    public static void main(String[] args) {

        // Step 1: Create the Spring IoC Container.
        // Step 2: Pass AppConfig.class to configure the container.
        // Step 3: Spring identifies @Configuration.
        // Step 4: Spring reads @ComponentScan and scans the specified package.
        // Step 5: Spring identifies AccountService, NotificationService and LoanService
        //         because these classes are annotated with @Component.
        // Step 6: Spring creates objects of these classes.
        // Step 7: Spring registers all three objects as beans inside the IoC Container.

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);


        // Step 8: Retrieve AccountService bean from the IoC Container.

        AccountService account = (AccountService) context.getBean("accountService");


        // Step 9: Retrieve NotificationService bean from the IoC Container.

        NotificationService notification = context.getBean(NotificationService.class);


        // Step 10: Retrieve LoanService bean from the IoC Container.

        LoanService loan = context.getBean(LoanService.class);


        // Step 11: Execute the respective service methods.

        account.checkBalance();
        notification.sendNotification();
        loan.applyLoan();


        // Step 12: Close the Spring IoC Container.

        context.close();
    }
}


// Q: Understanding @componentScan