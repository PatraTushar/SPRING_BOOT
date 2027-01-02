package springUsingAnnotation.Injection.NotificationImplementation;



public class EmailNotification extends NotificationService {

    @Override
    public void sendNotification() {
        System.out.println("Order confirmation sent through Email");
    }
}