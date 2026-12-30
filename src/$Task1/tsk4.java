package $Task1;

import java.util.Scanner;

public class tsk4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("ادخال المعدل");
        float avreage = input.nextFloat();

        if(avreage >= 50){
            System.out.println("ناجح");
        }else {
            System.out.println("راسب");
        }
    }



}
