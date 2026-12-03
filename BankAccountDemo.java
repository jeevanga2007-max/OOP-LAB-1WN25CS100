class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    BankAccount() { this("Null", "Null", 0.0); }
    BankAccount(String number, String holder, double openingBalance) {
        accountNumber = number;
        accountHolder = holder;
        balance = openingBalance;
    }
    void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

public class BankAccountDemo {
    public static void main(String[] args) {
        BankAccount emptyAccount = new BankAccount();
        emptyAccount.displayAccountInfo();
        System.out.println();
        BankAccount account = new BankAccount("100", "Jeevan", 100.0);
        account.displayAccountInfo();
    }
}
