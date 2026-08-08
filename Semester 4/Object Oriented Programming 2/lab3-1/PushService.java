public class PushService implements MessageService{
    public void sendMessage(String message){
        System.out.println("Sending Push: "+ message + "\n");
    }
}
