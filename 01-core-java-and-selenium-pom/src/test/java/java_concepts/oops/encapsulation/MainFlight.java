package java_concepts.oops.encapsulation;

import java.util.Arrays;

public class MainFlight {
    public static void main(String[] args) {

        String[] initialTags = {"tag1", "tag2" , "tag3"};
        FlightTicket f1 = new FlightTicket("PNR101","Praveen",25,initialTags);

        //Test invalid seat number (e.g., 222)
        try{
            f1.changeSeat(222);
        }catch (IllegalArgumentException e){
            System.out.println("Caught expected IllegalArgumentException: "+e.getMessage());
        }
        initialTags[2] = "Update Tag3";
        System.out.println("After mutating input array: " + Arrays.toString(f1.getBaggageTags()));


        // Test defensive copy on OUTPUT (modifying array returned by getter)
        String[] fetchedTags = f1.getBaggageTags();
        fetchedTags[1] = "TAMPERED-OUTPUT";
        System.out.println("After mutating getter array: " + Arrays.toString(f1.getBaggageTags()));;

        f1.checkIn();
        System.out.println("Checked In status now: " + f1.isCheckedIn());

        try {
            f1.changeSeat(45);
        } catch (IllegalStateException e) {
            System.out.println("Caught expected IllegalStateException: " + e.getMessage());
        }
        



    }
}

