package springUsingAnnotation.Example5;

import org.springframework.stereotype.Component;

@Component
public class PaymentService {

    public void makePayment() {

        System.out.println("Payment completed successfully");
    }
}