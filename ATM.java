import java.util.Scanner;

class ATMmachine{
    float balance;
    int PIN=1234;
    public void checkpin(){
        System.out.printf("Enter your pin");
        Scanner sc=new Scanner(System.in);
        int enteredpin=sc.nextInt();
        if(enteredpin==PIN){
            menu();
        }
        else{
            System.out.println("Enter valid pin");
        }
    }
    public void menu(){
        System.out.println("enter choice");
        System.out.println("1.Check A/C balance");
        System.out.println("2.Withdraw money");
        System.out.println("3.Deposit Balance");
        System.out.println("4.Exit");

        Scanner sc=new Scanner(System.in);
        int opt= sc.nextInt();
        if(opt==1){
            checkbalance();
        }
        else if(opt==2){
            withdraw();
        }
        else if(opt==3){
            Deposit();
        } else if (opt==4) {
            return;

        }
        else {
            System.out.println("Invalid choice");
        }

    }
    public void checkbalance(){
        System.out.println("Balance :"+balance);
    }
    public void withdraw(){
        System.out.println("Enter amount to withdraw");
        Scanner sc=new Scanner(System.in);
        float amount=sc.nextFloat();
        if(amount>balance){
            System.out.println("Insufficient balance");
        }
        else{
            balance=balance-amount;
            System.out.println("Money withdraw successful");
            menu();
        }

    }
    public void Deposit(){
        System.out.println("Enter the amount to deposit");
        Scanner sc=new Scanner(System.in);
        float amount=sc.nextFloat();
        balance=balance+amount;
        System.out.println("money deposited successfully");

    }
}















public class ATM {
    public static void main(String[] args) {
        ATMmachine atm=new ATMmachine();
        atm.checkpin();


    }
}
