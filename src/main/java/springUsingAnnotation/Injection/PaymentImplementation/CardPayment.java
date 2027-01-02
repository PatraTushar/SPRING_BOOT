package springUsingAnnotation.Injection.PaymentImplementation;


public class CardPayment extends PaymentService {

    @Override
    public void makePayment() {
        System.out.println("Payment completed through Credit/Debit Card");
    }
}
