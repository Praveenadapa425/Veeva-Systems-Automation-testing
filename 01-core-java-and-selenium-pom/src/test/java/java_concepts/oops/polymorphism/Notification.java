package java_concepts.oops.polymorphism;

public class Notification {
    protected String recipient;

    public Notification(String recipient){
        this.recipient = recipient;
    }

    public void send(String message){
        System.out.println("Sending genric notification to "+recipient+": "+ message);
    }

    public void send(String message,boolean isUrgent){
        if(isUrgent){
            send("[URGENT] "+ message);
        }else {
            send(message);
        }
    }
}

class EmailNotification extends Notification{
    private String subject;
     public EmailNotification(String recipient, String subject){
        super(recipient);
        this.subject = subject;
    }

    @Override
    public void send(String message) {
        System.out.println("EMAIL to " + recipient + " [Subject: " + subject + "] -> " + message);
    }
}


class SmsNotification extends Notification{

    public SmsNotification(String recipient){
        super(recipient);
    }

    @Override
    public void send(String message){
        System.out.println("SMS to " + recipient + " -> " + message);
    }

    public int getSegmenetCount(String message){
        return (int)Math.ceil(message.length()/160.0);
    }

}
