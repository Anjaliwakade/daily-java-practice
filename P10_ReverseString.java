
import java.util.Scanner;

public class P10_ReverseString {

    public static void main(String[] args) {

        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sobj.nextLine();

        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {

            char ch = str.charAt(i);
            rev = rev + ch;
        }

        System.out.println("Reverse String: " + rev);

        sobj.close();
    }
}

// AVAJ

/*
 * 
 * Complexity:
 * - Time: O(n²) with String concatenation.
 * - Extra space: O(n).
 * 
 * 
 * Why do we initialize the loop with str.length() - 1 instead of str.length()?
 * 
 * String indexing starts from 0 (same as arrays).
 * 
 * If String length = 4, indexes are 0, 1, 2, 3.
 * 
 * So, last index = str.length() - 1.
 * 
 * 
 */