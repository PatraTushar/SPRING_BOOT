package springUsingAnnotation.Example5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    // STEP 4: Spring creates the OrderService and PaymentService beans.
    // @Autowired injects the PaymentService bean into OrderService.

    @Autowired
    private PaymentService paymentService;

    public void placeOrder() {

        System.out.println("Order placed successfully");

        paymentService.makePayment();
    }
}