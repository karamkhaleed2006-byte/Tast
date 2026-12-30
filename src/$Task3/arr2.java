package $Task3;

import java.util.Scanner;

public class arr2 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int [][] number =new int[3][3];
        int max = number[0][0];

        for (int arr=0; arr < number.length; arr++){
            for (int log =0; log <number[0].length; log++){
                System.out.println("Enter the number arr " + arr+ " the log is "+ log);
                number[arr][log] = in.nextInt();
                if (max < number[arr][log]){
                    max =number[arr][log];
                }
            }
        }
        System.out.println("The Max = "+max);
    }
}
