package java_concepts.oops.inheritance;

public class BankAccount {
    protected final String accountNumber;
    protected double balance;

    public BankAccount(String accountNumber ,double balance){
        if(accountNumber == null || accountNumber.isBlank()){
            throw new IllegalArgumentException("Invalid account number");
        }
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount){
        if(amount > 0){
            balance += amount;
        }
    }

    public void withdraw(double amount){
        if(amount <= 0 || amount > balance){
            throw new IllegalStateException("Insufficient balance in "+accountNumber);

        }
        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }
}

class  SavingsAccount extends BankAccount {
    private final double minimumBalance;

    public SavingsAccount(String accountNumber,double intialBalance , double minimumBalance){
        super(accountNumber , intialBalance);
        this.minimumBalance = minimumBalance;
    }

    @Override
    public void withdraw(double amount){
        if(balance - amount < minimumBalance){
            throw new IllegalStateException("Withdrawal breaches minimum balance of "+ minimumBalance);
        }

        super.withdraw(amount);
    }

    public void applyAnnualInterset(double ratePercent){
        double interest = balance *(ratePercent/100.0);
        deposit(interest);
    }
}
