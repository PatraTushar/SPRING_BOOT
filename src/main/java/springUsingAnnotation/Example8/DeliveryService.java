package springUsingAnnotation.Example8;

import org.springframework.stereotype.Component;

@Component
public class DeliveryService {

    private String deliveryMode;

    public DeliveryService() {
    }

    public DeliveryService(String deliveryMode) {
        this.deliveryMode = deliveryMode;
    }

    public void deliver() {
        System.out.println(deliveryMode + " delivery selected");
    }
}