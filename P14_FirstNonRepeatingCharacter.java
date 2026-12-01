// Write a Java program to find the first character in a String that appears only once.

import java.util.Scanner;

public class P14_FirstNonRepeatingCharacter {

    public static void main(String[] args) {

        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the String : ");
        String str = sobj.nextLine().toLowerCase();

        boolean[] visited = new boolean[str.length()];

        for (int i = 0; i < str.length(); i++) {

            if (visited[i]) {
                continue;
            }

            char ch = str.charAt(i);
            int count = 1;

            for (int j = i + 1; j < str.length(); j++) {

                if (ch == str.charAt(j)) {
                    visited[j] = true;
                    count++;
                }
            }

            if (count == 1) {
                System.out.println("First Non-Repeating Character: " + ch);
                break;
            }
        }

        sobj.close();
    }
}
