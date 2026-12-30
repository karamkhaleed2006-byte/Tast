package $Task2;

import java.util.Scanner;

public class tskwhile2 {
    static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        int num = 0;
        int sum =0;
        int count =0;
        while (num !=-1){
            System.out.print("Enter grade : ");
             num=in.nextInt();
            if (num!=-1) {
                sum += num;
                count++;
            }
        }
        System.out.println("The sum = "+sum);
        System.out.println("The stedent number : "+count);
        System.out.println("Average = "+ (sum / count));
    }
}
