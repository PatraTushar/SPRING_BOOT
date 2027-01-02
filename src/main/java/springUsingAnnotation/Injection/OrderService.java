package springUsingAnnotation.Injection;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import springUsingAnnotation.Injection.DeliveryImplementation.DeliveryService;
import springUsingAnnotation.Injection.NotificationImplementation.NotificationService;
import springUsingAnnotation.Injection.PaymentImplementation.PaymentService;

@Component
public class OrderService {

    private PaymentService paymentService;

    private DeliveryService deliveryService;

    @Autowired
    @Qualifier("emailNotification")
    private NotificationService notificationService;


    // CONSTRUCTOR INJECTION
    // Two PaymentService beans are available.
    // @Qualifier selects the upiPayment bean.

    public OrderService(
            @Qualifier("upiPayment") PaymentService paymentService) {

        this.paymentService = paymentService;
    }


    // SETTER INJECTION
    // Two DeliveryService beans are available.
    // @Qualifier selects the expressDelivery bean.

    @Autowired
    public void setDeliveryService(
            @Qualifier("expressDelivery") DeliveryService deliveryService) {

        this.deliveryService = deliveryService;
    }


    // FIELD INJECTION
    // Two NotificationService beans are available.
    // @Qualifier selects the emailNotification bean.


    public void placeOrder() {

        paymentService.makePayment();

        deliveryService.deliverOrder();

        notificationService.sendNotification();
    }
}


// - With @Autowired on the setter: Spring automatically calls the setter and injects the dependency.
//- Without @Autowired: Spring does not automatically use that setter for dependency injection.