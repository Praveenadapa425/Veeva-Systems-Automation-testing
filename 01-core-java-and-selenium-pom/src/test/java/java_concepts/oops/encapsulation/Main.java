package java_concepts.oops.encapsulation;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("1234",5000);

        System.out.println("Account balance: "+account.getBalance());

    }

    public static class FlightTicket {

        //Immutable (cannot be changed one intilized
        private final String pnr;

        private String passengerName;
        private int seatNumber;
        private boolean isCheckedIn;
        private String[] baggageTags;  //mutable array

        public FlightTicket(String pnr,String passengerName , int seatNumber,String[] baggageTags) {

            if((pnr == null) || pnr.isBlank()){
                throw new IllegalArgumentException("pnr same canot be null or blank");
            }
            if(seatNumber <1 || seatNumber >180){
                throw  new IllegalArgumentException("Invalid Seat Number: "+seatNumber);
            }
            if(passengerName == null || passengerName.isBlank()){
                throw new IllegalArgumentException("Passenger name canot be null or blank");
            }

            this.pnr = pnr;
            this.passengerName = passengerName;
            this.isCheckedIn = false;

            //defensive copy
            this.baggageTags = (baggageTags == null)
                    ? new String[0]
                    : Arrays.copyOf(baggageTags , baggageTags.length);



        }

        public String getPnr() {
            return pnr;
        }

        public String getPassengerName() {
            return passengerName;
        }

        public int getSeatNumber() {
            return seatNumber;
        }

        public boolean isCheckedIn() {
            return isCheckedIn;
        }

        public String[] getBaggageTags() {
            //defensive copy
            return  Arrays.copyOf(baggageTags , baggageTags.length);
        }


        public void changeSeat(int newSeat){
            if(isCheckedIn()){
                throw new IllegalStateException("Cannot change seat after check-in.");
            }
            if(newSeat <1 || newSeat >180){
                throw new IllegalArgumentException("Seat number must be between 1 to 180: "+newSeat);
            }

            this.seatNumber = seatNumber;
        }

        public void checkIn(){
            isCheckedIn = true;
        }
    }
}
