package $Task2;

import java.util.Scanner;

public class fortat {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int x=in.nextInt();
        int sum =0;
        for (int connt=1; connt <=x;connt++){
            System.out.println(connt);
            sum += connt;
        }
        System.out.println(sum);
    }
}
