
import java.util.Scanner;

public class P12_CountVowelsConsonants {

    public static void main(String[] args) {

        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the String:");
        String str = sobj.nextLine();

        int vowels = 0;
        int consonants = 0;

        for (int i = 0; i < str.length(); i++) {

            char ch = Character.toLowerCase(str.charAt(i));

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowels++;
            } else if (ch >= 'a' && ch <= 'z') {
                consonants++;
            }
        }

        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);

        sobj.close();
    }
}

/*
 * 
 * Why do we use Character.toLowerCase() in this program?
 * 
 * We use Character.toLowerCase() to simplify the code and avoid checking both
 * uppercase and lowercase characters separately.
 * 
 * It converts uppercase characters into lowercase, so we can write a single
 * condition.
 * 
 * 
 * 
 * 
 * 
 */