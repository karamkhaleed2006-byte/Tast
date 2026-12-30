package $Task2;

import java.util.Scanner;

public class st1 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int eser =0;
        while (eser !=1234) {
            System.out.println("قوم بادخال كلمة السر ");
            eser = in.nextInt();
           if (eser != 1234) {
                System.out.println("Error");
            } else {
                System.out.println("تم بنجاح");
             }
        }

    }
}
