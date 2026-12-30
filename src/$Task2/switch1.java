package $Task2;
import java.util.Scanner;
public class switch1 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number 1-5 :");
        int number=in.nextInt();

        switch (number){
            case 1:
                System.out.println("Java — 4 ساعات");
                break;
            case 2:
                System.out.println("Math — 3 ساعات.");
                break;
            case 3:
                System.out.println("English — ساعتان.");
                break;
            case 4:
                System.out.println(" Physics — 3 ساعات.");
                break;
            case 5:
                System.out.println("Database — 4 ساعات.");
                break;
            default:
                System.out.println("Invalid Subject");
        }
    }
}
