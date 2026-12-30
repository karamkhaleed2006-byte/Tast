package $Task2;
import java.util.Scanner;
public class tskwhile3 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
//@all
//تمرين: اطبع جدول الضرب لرقم 7 (من 7 × 1 لـ 7 × 10). وبعدين احسب مجموع الأرقام الزوجية من 1 لـ 100.
     //  int count=1;
    //   while (count <=10){
    //       System.out.println("7x"+count +"="+ (7*count) );
     //      count++;
     //  }
    //   int num =1;
   //    int sum = 0;
    //   while (num <=100){
     //           if (num %2==0){
     //               sum+=num;
     //           }
     //     num++;
     //  }
     //   System.out.println("sum = "+sum);
   // }
        int count=1;
        int sum = 0;
     while (count<=100){
        if (count<=10){
            System.out.println("7x"+count +"="+ (7*count) );
        }
        if (count%2==0){
           sum+=count;
        }
         count++;
     }
        System.out.println("sum = "+sum);

    }

}
