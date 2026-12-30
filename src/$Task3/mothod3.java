package $Task3;

//اكتب برنامج يطلب من المستخدم إدخال عدد الطلاب، ثم يقوم بإدخال علامة كل طالب من 100.
//يجب أن يقوم البرنامج بتحديد تقدير كل طالب حسب الجدول التالي:
//العلامة	التقدير
//90 – 100	ممتاز
//80 – 89	جيد جدًا
//70 – 79	جيد
//60 – 69	مقبول
//أقل من 60	راسب
//المطلوب:
//2- Method باسم calculateAverage تستقبل مجموع العلامات وعدد الطلاب وتعيد المعدل.
//2- استخدام حلقة لإدخال علامات الطلاب.
//3- طباعة تقدير كل طالب.
//4- في النهاية طباعة معدل العلامات وعدد الناجحين والراسبين.

import java.util.Scanner;
import java.util.Locale;
public class mothod3 {

    public static double calculateAverage(double totalMark , int studentNumber){
        return totalMark / studentNumber;
    }

    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        in.useLocale(java.util.Locale.US);
        System.out.print("Enter the Student number = ");
        int number =in.nextInt();

        double total = 0;
        int pass = 0;
        int fail = 0;

        for (int count = 1 ; count <=number; count++){
            System.out.println("Enter the mark of student"+count+" = ");
            double mark =in.nextDouble();
            if (mark >=90 && mark <100){
                System.out.println(" ممتاز ");
                pass++;
            } else if (mark >=80 && mark <=89) {
                System.out.println(" جيد جدا ");
                pass++;
            } else if (mark >=70 && mark <=79) {
                System.out.println(" جيد ");
                pass++;
            } else if (mark >=60 && mark <=69) {
                System.out.println(" مقبول ");
                pass++;
            }else {
                System.out.println(" راسب ");
                fail++;
            }
            total +=mark;
        }

        System.out.println("Average = "+ calculateAverage(total,number));
        System.out.println("Number of pass students = "+pass);
        System.out.println("Number of fail students = "+fail);

    }

}
