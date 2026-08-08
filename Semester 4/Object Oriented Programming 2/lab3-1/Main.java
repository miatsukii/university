public class Main {
    public static void main(String[] args) {
        Notification n1 = new Notification (new EmailService());
        n1.notifyUser("hi email");

        Notification n2 = new Notification (new SmsService());
        n2.notifyUser("hi sms");

        Notification n3 = new Notification (new PushService());
        n3.notifyUser("hi push");
    }
}
