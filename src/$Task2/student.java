package $Task2;
import java.util.Scanner;
import java.util.Locale;
public class student {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in) ;
        in.useLocale(Locale.US);
        System.out.print("Enter is number students : ");
        int num = in.nextInt();
        for (int count =1; count <= num; count++){
            System.out.print("Enter the average");
            double avrg = in.nextDouble();
            if (avrg <=0 || avrg >=100){
                System.out.println("Error");
            } else if (avrg>=90) {
                System.out.println("A");
            }else if (avrg >=80 && avrg<90){
                System.out.println("B");
            }else if (avrg >=70&& avrg<80){
                System.out.println("C");
            }else if (avrg >= 60 && avrg <70){
                System.out.println("D");
            }else {
                System.out.println("F");
            }
        }
    }
}
