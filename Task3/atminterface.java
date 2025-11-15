import java.util.Scanner;
class acc {
    private double balance;
    public acc(double initialb){
        this.balance = initialb;
    }
    public double getbalance(){
        return balance;
    }
    public void deposit(double amount){
        balance+=amount;
    }
    public boolean withdraw(double amount){
        if(amount<=balance){
            balance-=amount;
            return true;
        }
        else{
            return false;
        }
    }
}

class atm {
    private acc a;
    private Scanner sc;
    public atm(acc a){
        this.a=a;
        this.sc=new Scanner(System.in);
    }
    public void menu(){
        while (true) {
            System.out.println("\n--------ATM--------");
            System.out.println("\n1.Check Balance");
            System.out.println("\n2.Deposit");
            System.out.println("\n3.Withdraw");
            System.out.println("\n4.Exit");
            System.out.println("\nChoose option");
            int ch=sc.nextInt();
            switch (ch) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    System.out.println("Thanks for using ATM!");
                    return;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }
    }
    private void checkBalance(){
        System.out.println("Yourr current balance is:"+a.getbalance());
    }
    private void deposit(){
        System.out.println("Enter amount to deposit:");
        double amount = sc.nextDouble();
        if(amount>0){
            a.deposit(amount);
            System.out.println("Successfully deposited"+amount);
        }
        else{
            System.out.println("Enter Positive value");
        }
    }
    private void withdraw(){
        System.out.println("Enter amount to withdraw:");
        double amount=sc.nextDouble();
        if(amount<=0){
            System.out.println("Enter Positive value");
            return;
        }
        if(a.withdraw(amount)){
            System.out.println("Successfully withdrawn "+amount);
        }
        else{
            System.out.println("Insufficient balance! Transaction Failed");
        }
    }
}

public class atminterface {
    public static void main(String args[]){
        acc u = new acc(5000);
        atm atm1 = new atm(u);
        atm1.menu();
    }
    
}