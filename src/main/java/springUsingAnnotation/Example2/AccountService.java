package springUsingAnnotation.Example2;


import org.springframework.stereotype.Component;

@Component
public class AccountService {

    public void checkBalance() {
        System.out.println("Account balance checked successfully");
    }
}