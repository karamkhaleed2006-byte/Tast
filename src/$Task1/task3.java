package $Task1;
import java.util.Scanner;
public class task3 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("قوم بإدخال السرعة الحاليه (كم/ساعة): ");
        int car = input.nextInt();
        if (car > 120){
            System.out.println("تجاوزت السرعة المحدودة, توجد مخالفة سرعة");
        }else {
            System.out.println( "السرعة طبيعية وآمنة");
        }
    }
}
