package java_concepts.oops.polymorphism;

import java.util.List;

public class MainNotification {
    public static void main(String[] args) {
        List<Notification>  mobileNotifications= List.of( new EmailNotification("Praveen@gmail.com","Depoly")
                , new SmsNotification("9876543210") );

        for(Notification n :mobileNotifications){

            //jvm dispatch to emailNotifi  or the SmsNotif
            n.send("i am praveen",true);

            //safe Downcating using the instanceof pattern mathcing
            if(n instanceof SmsNotification sms){
                System.out.println(sms.getSegmenetCount("Segement Count"));
            }
        }


        //2.Comple--Time polymorphism (method overloading)
        Notification n1 = new Notification("hello");
        n1.send("hello");

    }
}
