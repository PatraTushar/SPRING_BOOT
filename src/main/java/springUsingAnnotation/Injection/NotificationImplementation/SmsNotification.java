package springUsingAnnotation.Injection.NotificationImplementation;


public class SmsNotification extends NotificationService {

    @Override
    public void sendNotification() {
        System.out.println("Order confirmation sent through SMS");
    }
}