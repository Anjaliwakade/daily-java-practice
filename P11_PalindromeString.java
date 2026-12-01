
import java.util.Scanner;

public class P11_PalindromeString {

    public static void main(String[] args) {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the String : ");
        String str = sobj.nextLine();

        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            char ch = str.charAt(i);
            rev = rev + ch;

        }

        if (str.equals(rev)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }

        sobj.close();
    }

}

/*
 * 
 * Complexity:
 * - Time: O(n²) due to String concatenation.
 * - Space: O(n).
 */