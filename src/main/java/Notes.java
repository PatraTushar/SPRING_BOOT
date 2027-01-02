public class Notes {

    /*

    framework:- A framework is a collection of predefined classes,interfaces and tools that provides a standard structure
    for developing application and reduces the amount of code developer needs to write.

    tools:- Tools means ready made functionalities that helps developer perform specific tasks without writing everything from scratch.

    Microservices:- It is an architecture in which large application is divided into multiple small independent services.Each
    services handles a specific business functionality and communicate with other services through API.

    JPA(Java Persistence API):-It is a specification (set of rules/interfaces) for handling database operation in java using ORM(object relation mapping).

     */




    /*


Difference between Spring and Spring Boot

1. Configuration (Auto-Configuration)
In traditional Spring, as developers, we need to configure many things manually, such as creating separate XML configuration files, Specifying Classes (giving the name of a class so Spring can identify which class to use.),
Defining Beans(Creating an object of the specified class and managing that object as a Spring bean inside the IoC container.) This process is time-consuming.

To overcome this problem, Spring Boot provides a feature called Auto-Configuration.
 "Spring Boot provides a feature called Auto-Configuration, through which developers don't need to write manual configuration code for creating and configuring commonly required beans.
  By using the @SpringBootApplication annotation, Spring Boot automatically configures and manages the required beans internally."

As developers, we don't need to write lengthy XML configuration files or configure everything manually. We can focus more on business logic rather than configuration.

2. Dependency Management (Starter Dependencies)
In the traditional Spring Framework, developers need to identify and add multiple required dependencies individually to the pom.xml file. They also need to manage compatible dependency versions.
To simplify this process, Spring Boot provides a feature called Starter Dependencies. Starter dependencies group commonly required dependencies together.

Instead of adding multiple dependencies individually, developers can add a single starter dependency to the pom.xml file.

For example, spring-boot-starter-web provides commonly required dependencies for web development, such as Spring MVC, embedded Tomcat, and Jackson.


3. Embedded Server
- Traditional Spring: Developers need to configure and deploy the application on an external server like Tomcat.
- Spring Boot: Provides an embedded server like Tomcat, so developers can run the application directly without separately installing and configuring a server.



("Configuring beans means creating and registering objects (beans) inside the Spring IoC container.
Injecting the required beans means providing the dependent bean objects to another bean so that Spring can manage their dependencies.")

1. Managing Beans – How objects are created, registered and managed as Spring beans inside the IoC container.
2. Managing Dependencies – How objects are connected to each other by providing the required dependent objects through Dependency Injection.


     */





 /*
 DIFFERENCE BETWEEN SPRING XML, SPRING USING ANNOTATION AND SPRING BOOT USING ANNOTATION

 1. CONFIGURATION
    Spring XML        : Configuration is done using an XML file.
    Spring Annotation : Configuration is done using annotations and Java configuration classes.
    Spring Boot       : Configuration is mainly done using annotations, properties files and auto-configuration.

 2. BEAN CREATION
    Spring XML        : Beans are defined using the <bean> tag in the XML file.
    Spring Annotation : Beans are defined using @Component, @Service, @Repository and @Controller.
    Spring Boot       : Beans are defined using @Component, @Service, @Repository, @Controller and @Bean.

 3. DEPENDENCY INJECTION
    Spring XML        : DI is configured using <property> and <constructor-arg> in XML.
    Spring Annotation : DI is performed using @Autowired or constructor injection.
    Spring Boot       : DI is performed using @Autowired or constructor injection.

 4. AUTO CONFIGURATION
    Spring XML        : No Spring Boot auto-configuration; required configurations are done manually.
    Spring Annotation : No Spring Boot auto-configuration; configurations are done using annotations and Java classes.
    Spring Boot       : Provides auto-configuration based on available dependencies and application configuration.

 5. APPLICATION EXECUTION
    Spring XML        : ClassPathXmlApplicationContext is generally used.
    Spring Annotation : AnnotationConfigApplicationContext is generally used.
    Spring Boot       : SpringApplication.run() is used to start the application.
*/



    /*


    Dependency Injection:-It means providing the required object (dependency) to another class instead of creating it manually using the new keyword.

    Inversion Of Control(IOC):-It is the process in which the responsibility of creating and managing objects (beans) is transferred from the programmer/developer to the Spring Framework.


     */


    /*

    Maven is a build automation tool that is used to standardize our Java project and manage dependencies through a configuration file called pom.xml.

Before Maven, as developers, we had to manually download the required JAR files and add them to our application's classpath.
Because of this, developers had to spend more time on configuration rather than on the logical part of the application.

With Maven, we just need to go to the Maven Repository website, copy the required dependency, and add it to the pom.xml file of our application.
 Maven automatically downloads the required JAR files and manages the dependencies, which saves developers' time so they can
  concentrate more on the logical part rather than the configuration part.

     */



    /*

    Annotations:-"Annotations in Spring are metadata provided at the class, method, or field level that instruct the Spring container on how to configure,
     create, manage, and inject beans automatically, reducing the need for XML configuration."


    1) "@Configuration is an annotation used to indicate that a class contains bean definitions, and Spring should manage those beans inside the IoC container."

    2)"@Bean is an annotation placed above a method, indicating that the method returns a bean and Spring should manage that bean inside the IoC container."

    3)"@Component is an annotation used to mark a class as a Spring-managed component.
     It tells Spring to automatically detect the class during component scanning, create its object (bean), and manage it inside the IoC container."

     4)"@ComponentScan is an annotation used to tell Spring which packages to scan for classes annotated with @Component and its specialized annotations,
     so that Spring can automatically detect and register them as beans in the IoC container."

     5)"@Autowired is an annotation in Spring used for automatic dependency injection.
     It tells Spring to find the required bean from the IoC container and inject it into the dependent class."


     6)"@Qualifier is used along with @Autowired to specify which particular bean should be injected
      when multiple beans of the same type are available in the Spring IoC container."







     */


}
