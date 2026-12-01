
//Write a Java program to count the frequency of each character in a given String.

import java.util.Scanner;

public class P13_CharacterFrequency {

    public static void main(String[] args) {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the String : ");
        String str = sobj.nextLine().toLowerCase();

        boolean[] visited = new boolean[str.length()];

        for (int i = 0; i < str.length(); i++) {

            if (visited[i]) {
                continue;
            }
            int count = 1;

            char ch = str.charAt(i);

            for (int j = i + 1; j < str.length(); j++) {
                char cha = str.charAt(j);

                if (ch == cha) {
                    count++;
                    visited[j] = true;

                }

            }

            System.out.println(ch + " : " + count);
        }
        sobj.close();

    }

}
