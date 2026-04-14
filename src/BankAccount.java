public class BankAccount {
    private String owner;
    private double balance;
    static int accountCount;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
        accountCount++;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount < balance) {
            System.out.println("Недостаточно средств!");
        } else {
            balance -= amount;
        }
    }
    public  static void printAccounts() {
        System.out.println("Koличество счетов: "+accountCount);
    }


}
