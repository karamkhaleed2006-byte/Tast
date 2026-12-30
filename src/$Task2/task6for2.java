package $Task2;
import java.util.Scanner;
public class task6for2 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the Number : ");
        int num = in.nextInt();
        for (int count = 1; count<=10; count++){
            System.out.println(num+"x"+count+"="+(num*count));
        }
    }
}
