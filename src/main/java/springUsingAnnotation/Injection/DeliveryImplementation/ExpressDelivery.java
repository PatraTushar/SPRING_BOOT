package springUsingAnnotation.Injection.DeliveryImplementation;


public class ExpressDelivery extends DeliveryService {

    @Override
    public void deliverOrder() {
        System.out.println("Order delivered through Express Delivery");
    }
}