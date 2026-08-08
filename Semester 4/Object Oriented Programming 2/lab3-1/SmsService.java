public class SmsService implements MessageService{
    public void sendMessage(String message){
        System.out.println("Sending SMS: "+ message + "\n");
    }
}
