package java_concepts.oops.encapsulation;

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
}
