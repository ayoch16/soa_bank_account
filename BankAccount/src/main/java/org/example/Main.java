package org.example;
import java.util.Scanner;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BankAccount aya=new BankAccount(5000,55656);
        Scanner input = new Scanner(System.in);


        boolean flag=true;

        while (flag) {

            System.out.println("1- deposit  2- withdraw  3- show balance  4- stop 5- transaction 6-search");
            String option = input.next();

            if (option.equals("1")) {
                System.out.println("Enter money");

                if (input.hasNextInt()) {
                    int money = input.nextInt();
                    aya.deposit(money);
                } else {
                    System.out.println("Invalid input");
                    input.next(); //
                }

            } else if (option.equals("2")) {
                System.out.println("Enter money");

                if (input.hasNextInt()) {
                    int money = input.nextInt();
                    aya.Withdraw(money);
                } else {
                    System.out.println("Invalid input");
                    input.next();
                }

            } else if (option.equals("3")) {


                aya.getBalance();

            } else if (option.equals("4")) {
                flag = false;
                System.out.println("Program stopped");

            } else if (option.equals("5")) {
                aya.transaction();

            }
           else if(option.equals("6")) {

    System.out.println("Enter type: deposit or withdraw");

    String type = input.next();

    if(type.equalsIgnoreCase("deposit")) {

        aya.showDeposits();

    } else if(type.equalsIgnoreCase("withdraw")) {

        aya.showWithdraws();

    } else {

        System.out.println("Invalid type");
    }
}

            else {
                System.out.println("Invalid option");
            }
        }
    }

        }








            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//
//            sum();
//
//
//        Multiplication();
//        max(5,8,15);


//    static void sum() {
//        Scanner input = new Scanner(System.in);
//        int d = input.nextInt();
//       do {
//          System.out.println("Enter a number");
//       }while (input.hasNextLine());
//       if(d>0){
//           if (d % 2 == 0) {
//               System.out.println("even");
//           } else {
//               System.out.println("odd");
//           }
//       }
//       else{
//           System.out.println("negative or 0");
//       }
//
//    }
//    static void Multiplication() {
//        Scanner input = new Scanner(System.in);
//        int a = input.nextInt();
//        int b;
//        for (int i=1; i<11; i++){
//            b=a*i;
//            System.out.println("the result"+ i +"*"+a+ "=" +b);
//        }
//    }
//static  void max(int a,int b,int c)
//{
//   if (a>b && a>c)
//   {
//       System.out.println("max ="+ a);
//   }
//   else  if (b>a && b>c)
//   {
//       System.out.println("max ="+ b);
//   }
//   else
//   {
//       System.out.println("max ="+ c);
//   }



//}


