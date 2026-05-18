package org.example;
import java.util.HashMap;
import java.util.ArrayList;


public class BankAccount {
    double balance;
    int accountNumber;
    double limit=500;
    HashMap<String, ArrayList<Double>> history = new HashMap<>();


    BankAccount(double balance, int accountNumber) {
        this.balance=balance;
        this.accountNumber=accountNumber;

        history.put("Deposit", new ArrayList<>());
        history.put("Withdraw", new ArrayList<>());
    }
    public void getBalance() {
        System.out.println("Your balance is "+balance);
    }
    public void deposit(double money) {



        if (money>=0) {

            balance=balance+money;
            history.get("Deposit").add(money);


        }else{
            System.out.println("Insufficient money");
        }


    }
    public void Withdraw(double money) {
        if(balance>=money && money>=0&& limit>0) {
            limit-=money;
            balance=balance-money;
            history.get("Withdraw").add(money);

        }else  {
            System.out.println("Insufficient balance");
        }
    }
    public void transaction() {

        showDeposits();

        showWithdraws();
    }
    public void showDeposits() {

        System.out.println("deposit"+history.get("Deposit"));
    }

    public void showWithdraws() {

        System.out.println("withdraw"+history.get("Withdraw"));
    }

}
