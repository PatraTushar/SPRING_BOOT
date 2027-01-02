package springUsingAnnotation.Injection.DeliveryImplementation;


public class StandardDelivery extends DeliveryService {

    @Override
    public void deliverOrder() {
        System.out.println("Order delivered through Standard Delivery");
    }
}