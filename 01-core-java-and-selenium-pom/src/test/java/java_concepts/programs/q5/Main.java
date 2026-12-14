package java_concepts.programs.q5;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Payment>  payments = List.of(new UpiPayment("101", 3000), new WalletPayment("102", 2340),
        new CreditCardPayment("103", 5000));

        for(Payment p : payments){
            p.receipt();

            if(p instanceof UpiPayment upi){
                System.out.println( upi.refund());
            }
            if(p instanceof CreditCardPayment cred){
                System.out.println(cred.refund());
            }

        }
    }
}
