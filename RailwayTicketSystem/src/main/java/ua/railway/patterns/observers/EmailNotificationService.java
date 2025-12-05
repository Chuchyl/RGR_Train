package ua.railway.patterns.observers;

public class EmailNotificationService implements Observer {
    @Override
    public void update(String message) {
        System.out.println("[EMAIL SERVICE] Sending email: " + message);
    }
}