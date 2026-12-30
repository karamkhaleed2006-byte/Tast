package $Task3;

import java.util.Scanner;

public class sales {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double value=0;
        int sum =0;
        int ns=0;
        int con = 0;
        System.out.println("ادخال عدد الموظفين :");
        int number = in.nextInt();

        for (int count =1; count <=number ; count++) {
            System.out.println(" اسم الموظف : ");
            String name = in.next();
            System.out.println("ادخال قيمة المبيعات ");
            int sal = in.nextInt();
            if (sal >=5000){
                value =(sal * 0.10);
            } else if (sal >=3000&& sal<5000) {
                value =(sal * 0.7);
            } else if (sal >=1000 && sal<3000) {
                value =(sal * 0.5);
            }else {
                value =0;
            }

            sum += sal;

            if (ns >=3000){
                con++;
            }
            System.out.println(name +"\n"+"قيمة المبيعات :"+ sal +"\n"+"العمولة ="+ value );
        }
        System.out.println(con);
        System.out.println(sum);

    }
}
