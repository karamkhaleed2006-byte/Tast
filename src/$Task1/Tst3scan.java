package $Task1;

import java.util.Scanner;

public class Tst3scan {
   public static void main(String[] args) {
       Scanner inpot= new Scanner(System.in);

       System.out.println("The Name is" );
       String Name = inpot.nextLine();

       System.out.println("The university is ");
       String unv= inpot.next();

       System.out.println("The Age is ");
       int age = inpot.nextInt();

       System.out.println("The Name is" +" "+ Name);
       System.out.println("The university is" + " "+unv );
       System.out.println("The Age is" +" "+age );

    }
}
