package springUsingAnnotation.Example6;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    @Autowired
    @Qualifier("upi")
    private UpiPayment payment;

    public void placeOrder() {
        payment.makePayment();
    }
}