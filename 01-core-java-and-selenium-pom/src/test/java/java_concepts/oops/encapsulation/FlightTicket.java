package java_concepts.oops.encapsulation;

import java.util.Arrays;

public class FlightTicket {
    private final String pnr;
    private String passengerName;
    private int seatNumber;
    private boolean isCheckedIn;
    private String[] baggageTags;


    public FlightTicket(String pnr, String passengerName,int seatNumber ,String[] baggageTags)
    {
        if(pnr == null || pnr.isBlank()){
            throw new IllegalArgumentException("PNR must not be not or NULL");
        }
        if(passengerName == null || passengerName.isBlank()){
            throw new IllegalArgumentException("Passanger Name must not be null or blank :"+passengerName);
        }
        validatSeat(seatNumber);

        this.pnr = pnr;
        this.passengerName = passengerName;
        this.seatNumber = seatNumber;
        this.isCheckedIn = false;


        //defensive copying
        this.baggageTags = (baggageTags == null)
                ? new String[0]
                : Arrays.copyOf(baggageTags , baggageTags.length);
    }

    public void validatSeat(int seat){
        if(seat < 1 || seat >180) {
            throw new IllegalArgumentException("Seat Number should between 1 and 180 :" + seat);
        }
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
        //here using the defensive copying
        return Arrays.copyOf(baggageTags , baggageTags.length);
    }


    public void checkIn(){
        isCheckedIn = true;
    }

    public void changeSeat(int seatNumber){
        if(isCheckedIn){
            throw new IllegalStateException("Cannot change seat after check-in.");
        }
        validatSeat(seatNumber);
        this.seatNumber = seatNumber;

    }


}
