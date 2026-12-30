package $Task2;

import java.util.Scanner;

public class ATM {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int number =0;
        System.out.println(" ATM SYSTEM ");
        System.out.println("1. Check Balance ");
        System.out.println("2. Deposit Money ");
        System.out.println("3. Withdraw Money ");
        System.out.println("4. Exit");

        System.out.print("Choose an option: ");
        number = in.nextInt();

        int balance = 1000;
        do {
            switch (number){
                case 1:
                    System.out.println("Check Balance : "+balance);
                    System.out.print("Choose an option: ");
                    number = in.nextInt();
                    break;
                case 2:
                    System.out.println ("Deposit Money : ");
                    int depos = in.nextInt();
                    if (depos >0){
                        balance+=depos;
                        System.out.println("تم بنجاح"+ "\n" + "Balance : "+balance);
                    }
                    System.out.println("Choose an option: ");
                    number = in.nextInt();
                    break;
                case 3:
                    System.out.println("Withdraw Money : ");
                    int with= in.nextInt();
                    if (with>0){
                        if (with<=balance){
                            balance-=with;
                            System.out.println("تم بنجاح"+ "\n" + "Balance : "+balance);
                        }else {
                            System.out.println("الرصيد لا يكفي ");
                        }
                    }
                    System.out.println("Choose an option: ");
                    number = in.nextInt();
                    break;
                case 4 :
                    System.out.println(" انتهي البرنامج "+ " \n "+" شكرا على الاستخدام ");
                    break;
            }
        }while (number!=4);


    }
}
