import java.util.Scanner;
class BankAccount {
    int accountNumber;
    String accountHolderName;
    double balance;
    BankAccount(int accNo, String name, double bal) {
        accountNumber = accNo;
        accountHolderName = name;
        balance = bal;
    }
    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance       : " + balance);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter account number: ");
        int accNo1 = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter account holder name: ");
        String name1 = sc.nextLine();
        System.out.print("Enter initial balance: ");
        double bal1 = sc.nextDouble();
        BankAccount acc1 = new BankAccount(accNo1, name1, bal1);
        acc1.displayDetails();

        sc.close();
    }
}
