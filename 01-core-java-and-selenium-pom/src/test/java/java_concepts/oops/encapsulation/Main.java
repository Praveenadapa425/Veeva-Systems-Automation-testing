package java_concepts.oops.encapsulation;

import java_concepts.interfaces.extends_demo.B;

public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("1234",5000);

        System.out.println("Account balance: "+account.getBalance());

    }
}
