package $Task3;
//اكتب برنامج يطلب من المستخدم إدخال عددين صحيحين، ثم يقوم البرنامج بتنفيذ العمليات الحسابية التالية:
     //   1. حساب مجموع العددين.
//2. حساب الفرق بينهما.
//3. حساب حاصل ضربهما.
//4. حساب ناتج قسمة العدد الأول على الثاني.
  //      المطلوب:
   //     1- إنشاء Method باسم sum تستقبل عددين وتعيد المجموع.
//2- إنشاء Method باسم subtract تستقبل عددين وتعيد الفرق.
   //     3- إنشاء Method باسم multiply تستقبل عددين وتعيد حاصل الضرب.
//4- إنشاء Method باسم divide تستقبل عددين وتعيد ناتج القسمة.
//5- استدعاء جميع الدوال داخل main وطباعة النتائج.


import java.util.Scanner;

public class method1 {

    static int x = 0;
    static int y = 0;

    public static int sum(int num1,int num2){
        return num1 + num2;
    }
   // public static double sum(double num1,int num2){
   //     return num1 + num2;
   // }
   // public static double sum(double num1,double num2){
   //     return num1 + num2;
   // }
   // public static double sum(int num1,double num2){
  //      return num1 + num2;
  //  }
    //----------------------------------------------
    public static int subtract(int num1,int num2){
        return num2 - num1;
    }
   // public static double subtract(double num1,int num2){
     //   return num2 - num1;
   // }
   // public static double subtract(double num1,double num2){
   //     return num2 - num1;
   // }
   // public static double subtract(int num1,double num2){
  //      return num2 - num1;
  //  }
    //----------------------------------------------
    public static int multiply(int num1,int num2){
       return num1 * num2;
   }
   //public static double multiply(double num1,int num2){
     //   return num1 * num2;
   // }
    //public static double multiply(double num1,double num2){
    //    return num1 * num2;
    //}
 //   public static double multiply(int num1,double num2){
   //     return num1 * num2;
    //}
    //---------------------------------------------
    public static int divide(int num1,int num2){
        return num2 / num1;
    }
   // public static double divide(double num1,int num2){
    //    return num2 / num1;
    //}
   // public static double divide(double num1,double num2){
    //    return num2  / num1;
   // }
   // public static double divide(int num1,double num2){
    //    return num2 / num1;
   // }

    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter the Number = ");
         x=in.nextInt();
        System.out.print("Enter the Number = ");
        y=in.nextInt();

        System.out.println("sum = "+sum(x,y));
        System.out.println("subtract = "+subtract(x,y));
        System.out.println("multiply = " + multiply(x,y));
        if (y != 0) {
            System.out.println("Division = " + divide(x, y));
        } else {
            System.out.println("Cannot divide by zero");
        }

    }

}
