package springUsingAnnotation.Example6;



import org.springframework.stereotype.Component;

@Component("upi")
public class UpiPayment {

    public void makePayment() {
        System.out.println("Payment completed using UPI");
    }
}