package springUsingAnnotation.Example3;


import org.springframework.stereotype.Component;

@Component("paymentService")
public class CardPayment {

    public void pay() {
        System.out.println("Payment done through Card");
    }
}