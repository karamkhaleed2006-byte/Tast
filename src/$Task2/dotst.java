package $Task2;

import java.util.Scanner;

public class dotst {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num =0;
        String name;
        do {
            System.out.println("1- Say Hello");
            System.out.println("2- Show Your Name ");
            System.out.println("3- Show Your Age");
            System.out.println("4- Exit");
            System.out.println("Choose an option");
            num=in.nextInt();
            switch (num){
                case 1:
                    System.out.println("Hello Word");
                    break;
                case 2:
                    name = in.nextLine();
                    System.out.println("ادخال اسمك ");
                    name = in.nextLine();
                    System.out.println(name);
                    break;
                case 3:
                    System.out.println("ادخال عمرك  ");
                    int age = in.nextInt();
                    System.out.println(age);
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        }while (num!=4);

    }
}
