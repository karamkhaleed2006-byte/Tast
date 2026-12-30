package $Task2;

import java.util.Scanner;

public class tskwhile1 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num = 1;
        int sum = 0;
        int y = 0;
        int sung = 0;
        while (num <= 10) {
            System.out.println("Enter the number : ");
            int x = in.nextInt();
            if (x % 2 == 0) {
                y++;
            } else {
                sung++;
            }
            sum += x;
            num++;
        }
        System.out.println("The sum = " + sum);
        System.out.println("The avrg=" + (sum * 0.100)+"%");
        System.out.println("The even = " + y);
        System.out.println("The sung = " + sung);
    }
}
