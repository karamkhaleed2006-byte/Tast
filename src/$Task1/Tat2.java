package $Task1;

public class Tat2 {
    public static void main(String[] args){

        int a=5;
        int b=6;

        int x=a++;
        int y=++b;
        a+=b;
        b*=2;
        int result=a-b+x*y;
         System.out.println(a);
        System.out.println(b);
        System.out.println(x);
        System.out.println(y);
        System.out.println(result);
        System.out.println(a>b);

    }
}
