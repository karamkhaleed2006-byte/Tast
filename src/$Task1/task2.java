package $Task1;

import java.util.Locale;
import java.util.Scanner;
public class task2 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        input.useLocale(Locale.US);
        System.out.print("قوم بادخال وزن الشحنة (kg) : ");
        double kg = input.nextDouble();
        System.out.print("قوم بادخال سعر المنتج : ");
        double prise = input.nextDouble();
        if (kg < 5){
            int pr1=10;
            System.out.println(prise + pr1);
        }else {
            int pr2=25;
            System.out.println(prise + pr2);
        }
    }
}
