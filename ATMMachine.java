package OOPs;

import java.util.Scanner;

class ATM {
    float balance;
    int PIN=9167;


    ATM(){
        System.out.println("Enter your pin: ");
        Scanner sc = new Scanner(System.in);
        int enteredpin = sc.nextInt();
        if(enteredpin==PIN){
            menu();
        } else {
            System.out.println("enter a valid pin");
            menu();
        }

    }


    public void menu(){
        System.out.println("Enter your choice: ");
        System.out.println("1. Check A/C Balance");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Deposit Money");
        System.out.println("4. Exit");

        Scanner sc = new Scanner(System.in);
        int option = sc.nextInt();
        if (option==1){
            checkBalance();
        } else if(option==2){
            withdraw();
        } else if (option==3){
            deposit();
        } else if(option==4){
            return;
        } else {
            System.out.println("Enter a valid choice");
        }
    }
    public void checkBalance(){
        System.out.println("Balance: "+ balance);
        menu();
    }
    public void withdraw(){
        System.out.println("Enter the amount you want to withdraw");
        Scanner sc = new Scanner(System.in);
        float amount = sc.nextFloat();
        if(amount>balance){
            System.out.println("Insufficient balance");
        } else {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
            menu();
        }
    }
        public void deposit(){
            System.out.println("Enter the amount you want to deposit");
            Scanner sc= new Scanner(System.in);
            float amount = sc.nextFloat();
            balance=balance + amount;
            System.out.println("Money deposited Successfully");
            menu();
        }
    }

public class ATMMachine {
    public static void main(String[] args) {
    ATM obj = new ATM();
        
    }
    
}
