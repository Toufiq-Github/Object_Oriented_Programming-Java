 import java.util.Calendar;

public class Account {
    private int id;
    private double balance;
    private double annualInterestRate;
    private Calendar dateCreated;

   
    public Account() {
        this.id = 0;
        this.balance = 0.0;
        this.annualInterestRate = 0.0;
        this.dateCreated = Calendar.getInstance();
    }

    
    public Account(int id, double balance, double annualInterestRate) {
        this.id = id;
        this.balance = balance;
        this.annualInterestRate = annualInterestRate;
        this.dateCreated = Calendar.getInstance();
    }

    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    
    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public void setAnnualInterestRate(double annualInterestRate) {
        this.annualInterestRate = annualInterestRate;
    }

   
    public Calendar getDateCreated() {
        return dateCreated;
    }

    
    public double getMonthlyInterestRate() {
        return annualInterestRate / 12.0 / 100.0;
    }

   
    public double getMonthlyInterestAmount() {
        return balance * getMonthlyInterestRate();
    }

    
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Withdrawal amount exceeds account balance");
        }
    }

    
    public void deposit(double amount) {
        balance += amount;
    }
}


public class Main {
    public static void main(String[] args) {
        
        Account account = new Account(1122, 20000.0, 4.5);

        
        account.withdraw(2500.0);

        
        account.deposit(3000.0);

        
        System.out.printf("Balance: $%.2f\n", account.getBalance());
        System.out.printf("Monthly Interest: $%.2f\n", account.getMonthlyInterestAmount());
        System.out.printf("Date Created: %tF\n", account.getDateCreated());
    }
}
