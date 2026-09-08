public class BankAccount{
    private String accountName;
    private double balance;
    // constructor
    public BankAccount(String accountname,double balance){
        this.accountName=accountName;
        this.balance=balance;
              }
    // Deposit money
    public void deposit(double amount){
        if(amount > 0){
            balance=balance+amount;
            System.out.println("Deposit successful.");
        }else{
            System.out.println("Deposit amount must be positive.")
        }
    } 
    // Withdraw money
    public void withdraw(double amount){
        if(amount<=0){
            System.out.println("Withdrawal amount must be positive");
        }else if(amount>balance){
            System.out.println("Insufficient balance");
        } else{
            balance =balance-amount;
            System.out.println("Withdrawal was successful.");
        }
    }  
    // Get balance
    public double getBalance(){
        return balance;
    }       
}
public class Exercise1{
    public static void main(String[] args){
        BankAccount account =new BankAccount("Daakye Hene",100000);
        account.deposit(500);
        account.withdraw(200);
        System.out.println("Balance: " + account.getBalance());
    }
}