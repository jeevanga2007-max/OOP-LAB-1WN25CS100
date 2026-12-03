import transaction.Account;
import reports.TransactionReport;

public class PackageTransactionDemo {
    public static void main(String[] args) {
        Account account = new Account(1001, 5000);
        System.out.println("Initial Balance: " + account.getBalance());
        account.deposit(2000);
        account.withdraw(2000);
        account.withdraw(6000);
        new TransactionReport().generateReport(account);
    }
}
