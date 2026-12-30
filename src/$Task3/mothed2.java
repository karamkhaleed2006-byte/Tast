package $Task3;
//اكتب برنامج يطلب من المستخدم إدخال 5 أعداد صحيحة، ثم يقوم البرنامج بتحديد الأعداد الزوجية والفردية وحساب عدد كل نوع.
//
//المطلوب:
//1- إنشاء Method باسم isEven تستقبل العدد وتعيد true إذا كان زوجي، وfalse إذا كان فردي.
//2- إنشاء Method باسم printResult تستقبل عدد الأعداد الزوجية وعدد الأعداد الفردية وتطبع النتيجة.
//3- استخدام حلقة تكرارية لإدخال الأعداد الخمسة.
//4- استخدام Method isEven لتحديد نوع كل عدد.
//5- في النهاية اطبع عدد الأعداد الزوجية وعدد الأعداد الفردية.

import java.util.Scanner;

public class mothed2 {

    public static boolean isEvenI( int num ){
       return num % 2 == 0;
    }

    public static void printResult(int even , int odd){
        System.out.println("Number of even number = " + even);
        System.out.println("Number of odd number = " + odd);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int even = 0;
        int odd = 0;

        for (int count =1; count <=5 ; count++){
            System.out.println("Enter the number"+count+" = ");
            int num = in.nextInt();

            if(isEvenI(num)){
                even++;
            }else {
                odd++;
            }
        }

        printResult(even , odd);

    }
}
