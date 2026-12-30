package $Task1;

import java.util.Scanner;

public class taskm {
    public static boolean isPalindrome(String text) {
        int left = 0;
        int right = text.length() - 1;

        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        System.out.println("Enter the String ");
        String str = in.nextLine();

        if (isPalindrome(str)){
            System.out.println();
        }
        char c='#';
    }
}
