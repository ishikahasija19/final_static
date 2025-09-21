
public class BankAccount {

    public static String bankName = "RBI";
    public static int totalAccounts = 0;
    public String accountHolderName;
    public final int accountNumber;

    BankAccount(String accountHolderName, int accountNumber) {

        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        totalAccounts++;
    }

    public static void getTotalAccounts() {
        System.out.println("Total accounts: " + totalAccounts);
    }

    public void displayDetails() {
        if (this instanceof BankAccount) {
            System.out.println("Bank Name: " + bankName);
            System.out.println("Account Holder: " + accountHolderName);
            System.out.println("Account Number: " + accountNumber);
        }
    }

    public class main {

        public static void main(String[] args) {
            BankAccount ac1 = new BankAccount("ishika", 87876);
            BankAccount ac2 = new BankAccount("ishu", 67543);

            ac1.displayDetails();
            ac2.displayDetails();
            BankAccount.getTotalAccounts();
        }

    }
}
