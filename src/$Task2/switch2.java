package $Task2;

import java.util.Scanner;

public class switch2 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double num1;
        double num2;
        System.out.print("Enter number 1-5 : ");
        int x = in.nextInt();
        switch (x){
            case 1:
                System.out.print("Number 1 : ");
                 num1 = in.nextDouble();
                System.out.print("Number 2 : ");
                 num2 = in.nextDouble();
                System.out.print("Collection ="+(num1+num2));
                break;
            case 2:
                System.out.print("Number 1 : ");
                num1 = in.nextDouble();
                System.out.print("Number 2 : ");
                 num2 = in.nextDouble();
                System.out.print("Manner ="+(num2-num1));
                break;
            case 3:
                System.out.print("Number 1 : ");
                 num1 = in.nextDouble();
                System.out.print("Number 2 : ");
                num2 = in.nextDouble();
                System.out.print("Collection ="+(num1*num2));
                break;
            case 4:
                System.out.print("Number 1 : ");
                 num1 = in.nextDouble();
                System.out.print("Number 2 : ");
                 num2 = in.nextDouble();
                if (num2!=0){
                    System.out.print("Portion ="+(num1/num2));
                }else {
                    System.out.print("Invalid Operation");
                }
                break;
            case 5:
                System.out.print("Number 1 : ");
                 num1 = in.nextDouble();
                System.out.print("Number 2 : ");
                 num2 = in.nextDouble();
                if (num2!=0){
                    System.out.print("Remainder ="+(num1%num2));
                }else {
                    System.out.print("Invalid Operation");
                }
                break;
                default:
                System.out.println("Invalid Operation");
        }
    }
}
