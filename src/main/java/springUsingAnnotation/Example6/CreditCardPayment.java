package springUsingAnnotation.Example6;


import org.springframework.stereotype.Component;

@Component("creditCard")
public class CreditCardPayment {

    public void makePayment() {
        System.out.println("Payment completed using Credit Card");
    }
}