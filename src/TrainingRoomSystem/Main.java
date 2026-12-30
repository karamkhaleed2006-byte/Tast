package TrainingRoomSystem;

import java.util.Scanner;

public class Main {
    static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("ادخال عدد العملاء : ");
        int number_customer= input.nextInt();
        Customer[] customers = new Customer[number_customer];
        BankAccount[] bankAccounts=new BankAccount[number_customer];

        for (int count=0; count < number_customer;count++){
            System.out.print("معرف العميل : ");
            int id=input.nextInt();
            String n=input.nextLine();
            System.out.print("اسم العميل : ");
            String name=input.nextLine();
            System.out.print("رقم هاتف العميل : ");
            int phnumber=input.nextInt();
            customers[count]=new Customer(id,name,phnumber);
            System.out.println("************************");
        }

        for (int count=0; count < number_customer;count++){
            System.out.println("--- الحساب الخاص بالعميل "+(count+1)+" ---");
            System.out.print("رقم الحساب : ");
            int account_number=input.nextInt();
            System.out.print("الرصيد الاولي : ");
            double balance =input.nextDouble();
            bankAccounts[count]=new BankAccount(account_number,balance,customers[count]);
        }

        int choice;
        System.out.println(" اختار رقم من 1-6 : ");
        choice=input.nextInt();
        do {
            System.out.println("--- قائمة البنك ---");
            System.out.println(" 1- عرض جميع الحسابات ");
            System.out.println(" 2- ايداع مبلغ ");
            System.out.println(" 3- سحب مبلغ ");
            System.out.println(" 4- عرض حساب صاحب اعلي رصيد ");
            System.out.println(" 5- عرض اجمال المبلغ الموجود داخل البنك ");
            System.out.println(" 6- خروج ");
            choice=input.nextInt();

            switch (choice){
                case 1:
                    for (int i =0;i<number_customer;i++){
                        bankAccounts[i].displayAccount();
                        System.out.println("**************");
                    }
                    break;
                case 2:
                    System.out.print(" رقم الحساب : ");
                    int acnum = input.nextInt();
                    for (int i = 0; i <bankAccounts.length ; i++){
                        if (bankAccounts[i].getAccountNumber() == acnum){
                            System.out.print("ادخال مبلغ الايداع : ");
                            double amount = input.nextDouble();
                            bankAccounts[i].deposit(amount);

                        }else {
                            System.out.println(" الحساب غير موجود ");
                        }
                    }
                    break;
                case 3 :
                    System.out.print(" رقم الحساب : ");
                    int acnum1 = input.nextInt();
                    for (int i = 0; i <bankAccounts.length ; i++){
                        if (bankAccounts[i].getAccountNumber() == acnum1){
                            System.out.print("ادخال مبلغ المراد سحبه : ");
                            double amount = input.nextDouble();
                            bankAccounts[i].withdraw(amount);

                        }else {
                            System.out.println(" الحساب غير موجود ");
                        }
                    }
                    break;
                case 4 :
                    BankAccount maxAcount = bankAccounts[0];
                    for (int i =0; i < bankAccounts.length; i++){
                        if (bankAccounts[i].getBalance() > maxAcount.getBalance()){
                            maxAcount = bankAccounts[i];
                        }
                    }
                    maxAcount.displayAccount();
                    break;
                case 5 :
                    double total = 0;
                    for (int i =0; i < bankAccounts.length; i++){
                       total+=bankAccounts[i].getBalance();
                    }
                    System.out.println( "المبلغ الاجمالي : " + total);
                    break;
                case 6 :
                    System.out.println("خروج");
                    break;
                default:
                    System.out.println(" يرجي ادخال قيمة من 1-6 ");
            }

        }while (choice !=6);

    }

}
