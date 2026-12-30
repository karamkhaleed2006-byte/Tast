package $Task3;

import java.util.Scanner;

// اكتب برنامج يحاكي نظام حساب بنكي بسيط، بحيث يبدأ رصيد الحساب بمبلغ 1000 دينار.
// يعرض البرنامج القائمة التالية:
//  1. Check Balance
//2. Deposit
//3. Withdraw
//4. Exit
//  يطلب البرنامج من المستخدم اختيار العملية المطلوبة، ويستمر في عرض القائمة حتى يختار الخروج.
//      المطلوب
// - Method باسم showMenu لعرض القائمة.
//- Method باسم deposit تستقبل الرصيد والمبلغ المراد إيداعه وتعيد الرصيد الجديد.
//- Method باسم withdraw تستقبل الرصيد والمبلغ المراد سحبه وتعيد الرصيد الجديد.
//- Method باسم checkBalance تعرض الرصيد الحالي
// - منع إيداع مبلغ يساوي صفر أو أقل.
//- منع سحب مبلغ أكبر من الرصيد أو يساوي صفر أو أقل.
//- استخدام ... لاستمرار البرنامج حتى اختيار Exit.
public class method4 {

    public static void showMenu() {
        System.out.println(" ATM SYSTEM ");
        System.out.println("1. Check Balance ");
        System.out.println("2. Deposit Money ");
        System.out.println("3. Withdraw Money ");
        System.out.println("4. Exit");
        System.out.println("Chose is number 1 to 4");


    }
    public static int deposit(int balance, int amount) {
        if (amount <= 0) {
            System.out.println("Error");
        } else {
           balance += amount;
       }
       return balance;
    }
    public static int withdraw(int balance, int amount) {
        if (amount <= 0) {
            System.out.println("Error");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
        }
        return balance;
    }
    public static void checkBalance(int balance) {
        System.out.println("Current balance = " + balance);
    }

    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);

        int balance = 1000;
        int choice;

        do {
            showMenu();
            choice =in.nextInt();

            switch (choice){
                case 1:
                    checkBalance(balance);
                    break;
                case 2:
                    System.out.print("Enter the amount to deposit = ");
                    int amountdep = in.nextInt();
                    balance =deposit(balance,amountdep);
                    break;
                case 3:
                    System.out.print("Enter the amount to withdraw = ");
                    int amonutwith = in.nextInt();
                    balance=withdraw(balance,amonutwith);
                    break;
                case 4:
                    System.out.println(" Thank you for using the ATM. "+ " \n "+"  Goodbye ");
                    break;
                default:
                    System.out.println("Please choose from 1 to 4.");
            }
        }while (choice!=4);

    }

}
