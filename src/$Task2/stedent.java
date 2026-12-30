package $Task2;

import java.util.Scanner;

public class stedent {
    static void main(String[] args) {
        Scanner in =new Scanner(System.in);
            int suf = 0;
            int wet = 0;
        System.out.println("ادخال عدد الطلاب :");
        int num = in.nextInt();

        for (int count =1; count <=num ; count++) {
            System.out.println(" اسم الطالب : ");
            String name = in.next();
            System.out.println("ادخال درجات ثلاث مواد ");
            System.out.println("المادة الاولي :");
            double avrg1 = in.nextDouble();
            System.out.println("المادة الثانية :");
            double avrg2 = in.nextDouble();
            System.out.println("المادة الثالثة :");
            double avrg3 = in.nextDouble();

            double sum = (avrg1+avrg2+avrg3);
            double avrage = (sum/3);

            if (avrage >=90){
                System.out.println("ممتاز");
                suf++;
            } else if (avrage >=80 && avrage<90) {
                System.out.println("جيد جدا");
                suf++;
            } else if (avrage >=70 && avrage<80) {
                System.out.println("جيد ");
                suf++;
            } else if (avrage >=60 && avrage<70) {
                System.out.println("مقبول");
                suf++;
            }else {
                System.out.println("راسب");
                wet++;
            }
            System.out.println(name +"\n"+"sum"+ sum +"\n"+"Avrege :"+ avrage);
        }
    }
}
