public class BankAccount {
    public double balance;


    public BankAccount(double balance){
        this.balance = balance;
    }

    public void deposit(double amount){
        balance = balance + amount;
        System.out.println("Wpłacono " + amount + ", stan konta wynosi " + balance);


    }
    public void withdraw(double amount){
        balance = balance + amount;
        System.out.println("Wpłacono " + amount + ", stan konta wynosi " + balance);


    }

}
