package $Task1;

import java.util.Scanner;

public class tst4 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("قوم بادخال الراتب :");
        int prise = input.nextInt();

        if (prise <=0){
            System.out.println(" Fals ");
        }else if (prise <= 500 ){
            System.out.println("low");
        } else if (prise > 500 && prise < 1000) {
            System.out.println("Medivm");
        } else if (prise >= 1000 && prise < 2000) {
            System.out.println("Good");
        } else if (prise >= 2000) {
            System.out.println(" High");
        }else{
            System.out.println(" Fals ");
        }

    }
}
