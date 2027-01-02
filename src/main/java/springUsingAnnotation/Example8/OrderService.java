package springUsingAnnotation.Example8;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    @Autowired
    private DeliveryService deliveryService;

    public void placeOrder() {
        deliveryService.deliver();
    }
}
