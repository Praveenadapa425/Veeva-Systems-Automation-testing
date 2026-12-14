package java_concepts.programs.q7;


public class Account {

    private double balance;

    public double getBalance() {
        return balance;
    }

    public Account(double intialAmount){
        if(intialAmount < 0){
            throw new IllegalArgumentException("Amount should not be negitive");
        }
        this.balance = intialAmount;
    }


    public void withdraw(double amount) throws InsufficientBalanceException{
        if(balance < amount){
            throw new InsufficientBalanceException("You have insufficent Balance");
        }
        balance -= amount;
    }
}
class InsufficientBalanceException extends Exception{
    InsufficientBalanceException(String s){
        super(s);
    }
}
