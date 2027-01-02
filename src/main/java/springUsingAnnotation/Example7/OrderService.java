package springUsingAnnotation.Example7;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

// STEP 3: Spring scans this class and registers
// a bean named "orderService" in the IoC container.
@Component
public class OrderService {

    private int orderId;
    private String customerName;

    // STEP 9: Spring encounters @Autowired and searches
    // for a bean of type Restaurant.

    // STEP 10: Three Restaurant beans are available:
    // paradise, bawarchi and pistaHouse.

    // STEP 11: @Qualifier specifies that the "bawarchi" bean
    // must be injected into this field.

    @Autowired
    @Qualifier("bawarchi")
    private Restaurant restaurant;

    public OrderService() {
        // STEP 8: Spring creates the OrderService object.
        System.out.println("OrderService object is created");
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }
}