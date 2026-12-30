package TrainingRoomSystem;

public class BankAccount {

    private int accountNumber;
    private double balance;
    private Customer owner;

    public BankAccount(int accountNumber, double balance, Customer owner){
        this.accountNumber=accountNumber;
        this.balance=balance;
        this.owner=owner;
    }

    public void  deposit(double amount){
        if (amount > 0){
            balance+=amount;
            System.out.println("Deposit successful.New balance: "+ balance);
        }else {
            System.out.println("Error, Deposit must be greater than 0.");
        }
    }

    public void withdraw(double amount){
        if (amount <= 0) {
            System.out.println("Error, Withdraw must be greater than 0.");
        } else if (amount > balance) {
            System.out.println("Error, Your balance is: " + balance);
        } else {
            balance -= amount;
            System.out.println("Withdraw successful. New balance: " + balance);
        }
    }

    public void displayAccount(){
        System.out.println("رقم الحساب : " + accountNumber +"\n "+" الرصيد : " + balance);
        owner.displayCustomer();
    }

    public double getBalance() {
        return balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }
}
