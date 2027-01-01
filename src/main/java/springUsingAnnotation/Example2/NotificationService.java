package springUsingAnnotation.Example2;


import org.springframework.stereotype.Component;

@Component
public class NotificationService {

    public void sendNotification() {
        System.out.println("Transaction notification sent to customer");
    }
}