package $Task1;
import java.util.Scanner;
import java.util.Locale;
public class Tck1 {

    public static void main(String[] args) {
        Scanner inpot = new Scanner(System.in);
        inpot.useLocale(Locale.US);

        //1- يطلب من المستخدم إدخال اسم المنتج (نص).
        System.out.print("Enter the category :");
        String cat = inpot.next();

        System.out.print("Enter price :" );
        double ps = inpot.nextDouble();
        //3- يطلب من المستخدم إدخال الكمية المشتراة كاملة(عدد صحيح).
        System.out.print("Enter quantity :" );
        int qun = inpot.nextInt();
        //2- يطلب من المستخدم إدخال سعر القطعة الواحدة (عدد عشري).

        //4- يحسب إجمالي المبلغ قبل الخصم
        double amt = ps*qun;
        //5- يحسب قيمة الخصم بفرض أن قيمة الخصم ثابتة بنسبة 10% على الإجمالي.
        double nets = amt*0.10;// =amt*10%
        //6- يحسب المبلغ النهائي المطلوب دفعه بعد الخصم.
        double fen = amt-nets;
        //7- يطبع تقرير كامل باسم المنتج +  سعر القطعة + الكمية + الاجمالي قبل الخصم + قيمة الخصم + المبلغ النهائي للدفع
        System.out.println("Category : "+cat +" | "+"Quantity : "+ qun +" | "+"Price : "+ ps +" | "+"Total Amount : " +" "+ amt+ " | "+"Discount Amount : " + " " + nets +" | "+"Final price : " + " " + fen );
        System.out.println("Category : "+cat + "\n"+"Quantity : "+ qun +" \n "+"Price : "+ ps +" \n "+"Total Amount : " +" "+ amt+ " \n "+"Discount Amount : " + " " + nets +" \n "+"Final price : " + " " + fen );
    }
}
