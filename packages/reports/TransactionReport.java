package reports;

import transaction.Account;

public class TransactionReport {
    public void generateReport(Account account) {
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Available Balance: " + account.getBalance());
    }
}
