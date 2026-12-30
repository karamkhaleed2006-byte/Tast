package $Task1;

import java.util.Scanner;

public class age {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(" اكم عمرك :");
        int age = input.nextInt();

        if (age <=0 || age > 140){
            System.out.println(" خطا ");
        }else if (age <= 18 ){
            System.out.println("طفل");
        } else if (age > 18 && age < 65) {
            System.out.println("شباب");
        } else if (age >= 65) {
            System.out.println("عجوز");
        }

    }
}
