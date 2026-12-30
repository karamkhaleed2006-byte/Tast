package $Task3;

import java.sql.SQLOutput;
import java.util.Scanner;

public class method5 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double sum =0;
        double add =0;
        double odd =100;
        System.out.println("Enter the number of students :");
        int number =in.nextInt();
        double [] avrege = new double[number];
        for (int i =0; i<avrege.length; i++){
            System.out.println("Enter the Avrege of student :"+(i+1));
            avrege[i]=in.nextDouble();
            sum+= avrege[i];
            if (add < avrege[i]){
                add = avrege[i];
            }
            if (odd > avrege[i]){
                odd = avrege[i];
            }
        }
        System.out.println("----------------------------");
        for (int i=0; i<avrege.length; i++){
            System.out.println(avrege[i]);
        }
        System.out.println("----------------------------");
        System.out.println(sum);
        System.out.println(add);
        System.out.println(odd);
    }
}
