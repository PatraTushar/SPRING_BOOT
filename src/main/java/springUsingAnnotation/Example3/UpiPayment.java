package springUsingAnnotation.Example3;



import org.springframework.stereotype.Component;

@Component("paymentService")
public class UpiPayment {

    public void pay() {
        System.out.println("Payment done through UPI");
    }
}