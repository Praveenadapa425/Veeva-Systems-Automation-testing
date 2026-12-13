package java_concepts.oops.encapsulation;

import java.util.Arrays;

public class BankAccount {
    private final String customerId;
    private double balance;

    public BankAccount( String customerId,double balance) {
        this.balance = balance;
        this.customerId = customerId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public double getBalance() {
        return balance;
    }

    public static class MainFlight {
        public static void main(String[] args){
            try{

                String[] initialTags = {"BAG-101", "BAG-102"};
                Main.FlightTicket f1 = new Main.FlightTicket("pnr01","Praveen", 25,initialTags);
                f1.changeSeat(222);

                System.out.println(f1.getSeatNumber());
            }catch(Exception e){
                System.out.println(e.getMessage());
            }


            String[] initialTags = {"BAG-101", "BAG-102"};
            Main.FlightTicket ticket = new Main.FlightTicket("PNR9876", "Praveen", 14, initialTags);

            System.out.println("Ticket Created -> PNR: " + ticket.getPnr()
                    + ", Passenger: " + ticket.getPassengerName()
                    + ", Seat: " + ticket.getSeatNumber()
                    + ", Checked In: " + ticket.isCheckedIn());

            // 2. Test defensive copy on INPUT (modifying original array after constructor)
            initialTags[0] = "TAMPERED-INPUT";
            System.out.println("After mutating input array: " + Arrays.toString(ticket.getBaggageTags()));

            // 3. Test defensive copy on OUTPUT (modifying array returned by getter)
            String[] fetchedTags = ticket.getBaggageTags();
            fetchedTags[1] = "TAMPERED-OUTPUT";
            System.out.println("After mutating getter array: " + Arrays.toString(ticket.getBaggageTags()));

            // 4. Test invalid seat number (e.g., 222) -> should throw IllegalArgumentException
            try {
                ticket.changeSeat(222);
            } catch (IllegalArgumentException e) {
                System.out.println("Caught expected IllegalArgumentException: " + e.getMessage());
            }

            // 5. Check in the passenger, then try changing seat -> should throw IllegalStateException
            ticket.checkIn();
            System.out.println("Checked In status now: " + ticket.isCheckedIn());

            try {
                ticket.changeSeat(45);
            } catch (IllegalStateException e) {
                System.out.println("Caught expected IllegalStateException: " + e.getMessage());
            }
        }

        }
}
