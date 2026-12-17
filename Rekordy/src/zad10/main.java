package zad10;

public class main {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("PL12 3456 7890", 1500.50);
        BankAccount acc2 = new BankAccount("PL98 7654 3210"); // wywołuje dodatkowy konstruktor z saldem 0.0

        System.out.println(acc1); // BankAccount[accountNumber=PL12 3456 7890, balance=1500.5]
        System.out.println(acc2); // BankAccount[accountNumber=PL98 7654 3210, balance=0.0]
    }
}