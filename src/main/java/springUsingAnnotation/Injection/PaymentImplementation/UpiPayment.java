package springUsingAnnotation.Injection.PaymentImplementation;



public class UpiPayment extends PaymentService {

    @Override
    public void makePayment() {
        System.out.println("Payment completed through UPI");
    }
}