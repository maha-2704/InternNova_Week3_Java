class BankAccount {
    String holderName;
    long accNo;
    double balance;
    static int totalAccounts = 0;

    BankAccount(String holderName, long accNo, double balance) {
        this.holderName = holderName;
        this.accNo = accNo;
        this.balance = balance;
        totalAccounts++;
    }

    void display() {
        System.out.println("Holder Name    : " + holderName);
        System.out.println("Account Number : " + accNo);
        System.out.println("Balance        : " + balance);
        System.out.println();
    }
}

public class BankMain {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount("Ravi", 1001, 5000);
        BankAccount a2 = new BankAccount("Meena", 1002, 12000);
        BankAccount a3 = new BankAccount("Suresh", 1003, 7500);

        a1.display();
        a2.display();
        a3.display();

        System.out.println("Total accounts: " + BankAccount.totalAccounts);
    }
}
