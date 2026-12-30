package $Task1;
import java.util.Scanner;
public class task4 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter order amount: ");
        int order =in.nextInt();
        int cost = 0;

        if (order <=0 ){
            System.out.println("error");
        }else if (order<20){
            cost=5;
        } else if (order >=20 && order<50) {
            cost=3;
        } else if (order >=50) {
            cost=0;
        }
        int total = order+cost;
        System.out.println("Delivery cost: " +cost);
        if (total<=0) {
            System.out.println("Total amount: error");
        }else {
            System.out.println("Total amount: " +total);
        }
    }
}
