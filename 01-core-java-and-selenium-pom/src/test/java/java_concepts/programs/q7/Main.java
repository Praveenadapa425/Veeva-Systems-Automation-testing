package java_concepts.programs.q7;

import java_concepts.access.A;

public class Main {



    public static void main(String[] args) throws InsufficientBalanceException {
        Account a1 = new Account(5000);

        a1.withdraw(500);
        System.out.println(a1.getBalance());
        try{
            a1.withdraw(70000);
        }catch(InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }

        //throws keyword  used to handle the checked Exception ,it used in menthod
        //throw keyword used explicitly throw the checked or unchecked Expection

        try{
            Account a2 = new Account(-250);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}
