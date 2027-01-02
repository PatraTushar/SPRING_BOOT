package springUsingAnnotation.Example5;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("springUsingAnnotation.Example5")
public class AppConfig {

    // STEP 2: Spring identifies this as a configuration class.

    // STEP 3: @ComponentScan tells Spring to scan the specified package
    // and identify classes annotated with @Component.

}