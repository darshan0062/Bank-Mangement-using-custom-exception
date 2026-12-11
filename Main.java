
import java.util.Scanner;

class insufficientbalance extends Exception {

    public insufficientbalance() {
        super("Insuffcient Balance");
    }
}

class invalidamountException extends Exception {

    public invalidamountException() {
        super("inavlid ammount");
    }

}

class bankaccount {

    String accountholdername;
    long accountnumber;
    double accountbalance;

    bankaccount(String accountholdername, long accountnumber, double accountbalance) {
        this.accountholdername = accountholdername;
        this.accountnumber = accountnumber;
        this.accountbalance = accountbalance;
    }

    double depositmoney(double amount) throws Exception {
        if (amount <= 0) {

            invalidamountException ie = new invalidamountException();
            throw ie;
        } else {
            return accountbalance = accountbalance + amount;
        }
    }

    double withdraw(double withdrawamount) throws Exception {
        if (withdrawamount > accountbalance || withdrawamount <= 0) {
            insufficientbalance ise = new insufficientbalance();
            throw ise;
        } else {
            return accountbalance = accountbalance - withdrawamount;
        }
    }

    void balance() {
        System.out.println(accountbalance);
    }
}

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = sc.next();
        System.out.println("Enter account Number");
        long number = sc.nextLong();
        System.out.println("Enter Balance");
        double balance = sc.nextDouble();

        bankaccount b = new bankaccount(name, number, balance);
        int ch;
        do {
            System.out.println("Enter your Choice ");
            System.out.println("1 --> deposit");
            System.out.println("2 --> withdraw");
            System.out.println("3 --> check Balance");
            System.out.println("4 --> Exit");
            ch = sc.nextInt();
            switch (ch) {
                case 1:
                    try {
                        System.out.println("enter deposit amount");
                        double da = sc.nextDouble();
                        b.depositmoney(da);

                        System.out.println("Bank Holder Name :" + b.accountholdername);
                        System.out.println("Account Number :" + b.accountnumber);
                        System.out.println("Deposite Succesfull");
                        System.out.print("Total Balance: ");
                        b.balance();
                        System.out.println("Transaction Completed");

                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 2:
                    try {
                        System.out.println("enter withdraw amount");
                        double wa = sc.nextDouble();
                        b.withdraw(wa);

                        System.out.println("Bank Holder Name :" + b.accountholdername);
                        System.out.println("Account Number :" + b.accountnumber);
                        System.out.println("Withdraw Succesfull");
                        b.balance();
                        System.out.println("Transaction Completed");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    System.out.println("Bank Holder Name :" + b.accountholdername);
                    System.out.println("Account Number :" + b.accountnumber);
                    b.balance();
                    break;
                case 4:
                    System.out.println("thanks for using Atm service");
            }

        } while (ch != 4);

    }
}
