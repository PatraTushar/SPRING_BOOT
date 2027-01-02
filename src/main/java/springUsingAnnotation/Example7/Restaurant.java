package springUsingAnnotation.Example7;



import org.springframework.stereotype.Component;

// STEP 1: Spring scans this class because of @ComponentScan.
// STEP 2: Spring registers a bean named "paradise" in the IoC container.
@Component("paradise")
public class Restaurant {

    private String restaurantName;

    public Restaurant() {
        // STEP 7: Constructor executes when Spring creates this bean.
        System.out.println("Restaurant object is created");
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }
}