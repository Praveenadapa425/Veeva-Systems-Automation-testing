package java_concepts.programs.q5;


public abstract class Payment {
    private  String paymentId;
    private double amount;

    public Payment(String paymentId , double amount){
        this.paymentId = paymentId;
        if(amount <= 0){
            throw new IllegalArgumentException("amount needed to be positive");
        }
        this.amount = amount;

    }
    public double getAmount(){
        return amount;
    }

    abstract double calcucalteFee();

    public void receipt(){
        System.out.println("Id: " +paymentId+" Amount: "+amount+" Fee: "+calcucalteFee()+"  Total: "+(amount+calcucalteFee()));
    }


    @Override
    public String toString() {
        return "Payment{" +
                "paymentId='" + paymentId + '\'' +
                ", amount=" + amount +
                '}';
    }
}

class CreditCardPayment extends Payment implements Refundable{
    double feePercentage = 2;
    public CreditCardPayment(String paymentId , double amount){
        super(paymentId,amount);
    }

    @Override
    double calcucalteFee() {
        return getAmount() * (feePercentage / 100.0);
    }


    @Override
    public double refund() {
        return getAmount();
    }
}

class UpiPayment extends Payment implements Refundable{

    public UpiPayment(String paymentId , double amount){
        super(paymentId,amount);
    }

    @Override
    double calcucalteFee() {
        return 0;
    }

    @Override
    public double refund(){

        return getAmount();
    }

}
class WalletPayment extends Payment{
    double feePercentage = 5;
    public WalletPayment(String paymentId , double amount){
        super(paymentId,amount);
    }

    @Override
    double calcucalteFee() {
        return getAmount() * (feePercentage / 100.0);
    }

}

