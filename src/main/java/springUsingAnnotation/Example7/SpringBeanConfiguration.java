package springUsingAnnotation.Example7;




import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

// STEP 1: Spring reads this configuration class.
@Configuration

// STEP 2: Spring scans the specified package
// to identify classes annotated with @Component.
@ComponentScan("springUsingAnnotation.Example7")
public class SpringBeanConfiguration {

    // STEP 4: Spring identifies this @Bean method.
    // STEP 5: Spring executes the method and registers
    // the returned Restaurant object with bean name "bawarchi".
    @Bean
    public Restaurant bawarchi() {

        Restaurant r = new Restaurant();
        r.setRestaurantName("Bawarchi");

        return r;
    }

    // STEP 6: Spring executes this method and registers
    // the returned object with bean name "pistaHouse".
    @Bean
    public Restaurant pistaHouse() {

        Restaurant r = new Restaurant();
        r.setRestaurantName("Pista House");

        return r;
    }
}