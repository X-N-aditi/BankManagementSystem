// Mini project
// Bank - Account Management System

abstract class BankAccount {

    protected String accountNumber;
    protected double balance;
    protected String ownerName;

    abstract void deposit(double amount);
    abstract void withdraw(double amount);

    void displayBalance(){
        System.out.println("Current Balance: " + balance);
    }
}

class SavingAccount extends BankAccount {

    private double interestRate;

    SavingAccount(double interestRate) {
        this.interestRate = interestRate;
        this.balance = 0.0;
    }

    public void deposit(double amount){
        balance += amount + (amount * interestRate / 100);
        System.out.println("SavingAccount -> Deposited: " + amount + " with interest: " + interestRate + "%");
    }

    public void withdraw(double amount){
        if(amount > 0 && amount <= balance){
            balance -= amount;
            System.out.println("SavingAccount -> Withdrawn: " + amount);
        }else {
            System.out.println("SavingAccount -> Insufficient balance");
        }
    }
}

class CurrentAccount extends BankAccount {

    private double overdraftLimit;

    CurrentAccount(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
        this.balance = 0.0;
    }

    public void withdraw(double amount){
        if(amount <= balance + overdraftLimit){
            balance -= amount;
            System.out.println("CurrentAccount -> Withdrawn: " + amount);
        }else {
            System.out.println("CurrentAccount -> Overdraft limit exceeded");
        }
    }

    public void deposit(double amount){
        balance += amount;
        System.out.println("CurrentAccount → Deposited: " + amount);
    }
}

class Customer {
    private BankAccount account;
    private String name;
    private String email;

    public Customer(String name) {
        this.name = name;
    }

    public void setAccount(BankAccount account) {
        this.account = account;
    }

    public BankAccount getAccount() {
        return account;
    }

    public String getName(){
        return name;
    }

    public void setname(String name){
        this.name = name;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public void displayCustomerInfo(){
        System.out.println("\nCustomer Name: " + name);
        if (account != null) {
            account.displayBalance();
        } else {
            System.out.println("No account linked yet.");
        }
    }
}

public class BankSystem {
    public static void main(String [] args){
        Customer c1 = new Customer("Aditi");
        Customer c2 = new Customer("Nikhil");

        SavingAccount sa = new SavingAccount(5.0);
        sa.deposit(1000);
        sa.withdraw(500);
        sa.displayBalance();

        c1.setAccount(sa);
        c1.displayCustomerInfo();

        CurrentAccount ca = new CurrentAccount(2000);
        ca.deposit(1500);
        ca.withdraw(3000);
        ca.displayBalance();

        c2.setAccount(ca);
        c2.displayCustomerInfo();
    }
}
