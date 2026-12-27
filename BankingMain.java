abstract class Account {
    abstract void calculateInterest();

    void welcome() {
        System.out.println("Welcome to our Bank");
    }
}

class BankAccount extends Account {
    private long accNo;
    private String holderName;
    private double balance;

    public long getAccNo() {
        return accNo;
    }

    public void setAccNo(long accNo) {
        this.accNo = accNo;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Balance cannot be negative");
        }
    }

    @Override
    void calculateInterest() {
        double interest = balance * 4 / 100;
        System.out.println("Interest (4%)  : " + interest);
    }
}

public class BankingMain {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        acc.setAccNo(5001);
        acc.setHolderName("Anitha");
        acc.setBalance(10000);

        acc.welcome();
        System.out.println("Account Number : " + acc.getAccNo());
        System.out.println("Holder Name    : " + acc.getHolderName());
        System.out.println("Balance        : " + acc.getBalance());
        acc.calculateInterest();

        acc.setBalance(-500);
    }
}
