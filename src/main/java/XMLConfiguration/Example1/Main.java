package XMLConfiguration.Example1;


import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        // STEP 1: Create IoC container
        // Spring reads applicationContext.xml
        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("Example1.xml");


        // STEP 2: Get Employee bean from IoC container
        Employee emp = context.getBean("employee", Employee.class);


        // STEP 3: Call employee method
        emp.displayEmployee();


        // STEP 4: Close IoC container
        // Spring calls destroy method for singleton beans
        context.close();
    }
}


/*
1. CONSTRUCTOR INJECTION:
   Providing the required dependencies through the constructor of a class.

2. SETTER INJECTION:
   Providing the required dependencies through setter methods of a class.

3. FIELD INJECTION:
   Providing the required dependencies directly to the instance variables (fields) of a class using @Autowired.
*/



// Yes. In Spring XML, when you specify a variable/property name using the <property> tag,
// Spring automatically calls the corresponding setter method.

/*

<property name="name" value="Tushar"/>

            |
            |
           \ /



           private String name;

      public void setName(String name) {
         this.name = name;
}

 */



/*

<constructor-arg value="Tushar"/>

            |
            |
           \ /

      public Student(String name) {
          this.name = name;
      }
 */