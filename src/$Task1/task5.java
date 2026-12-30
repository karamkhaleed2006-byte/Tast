package $Task1;

import java.util.Scanner;

public class task5 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter three sides");
        System.out.print(" sides one : ");
        int si1=in.nextInt();
        System.out.print(" sides two : ");
        int si2=in.nextInt();
        System.out.print(" sides three : ");
        int si3=in.nextInt();

        if (si1+si2<=si3 || si1+si3<=si2 || si2+si3<=si1  && si1 <=0 && si2 <=0 && si3<=0 ){
            System.out.println("Invalid Triangle");
        }else if (si1==si2 && si1==si3 && si2==si3){
          System.out.println("Equilateral");
        } else if (si1 == si2 || si1 == si3 || si2 == si3) {
           System.out.println("Isosceles");
        } else if (si1 != si2 || si1 != si3 || si2 != si3){
            System.out.println("Scalene");
        }

    }
}
