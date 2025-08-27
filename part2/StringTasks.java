package part2;

import java.util.Scanner;

public class StringTasks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String first = input.next();
        String second = input.next();

        // 1. jumlah panjang string
        int totalLength = first.length() + second.length();
        System.out.println(totalLength);

        // 2. perbandingan lexicographic (pakai ternary operator)
        System.out.println(first.compareTo(second) > 0 ? "Yes" : "No");

        // 3. kapitalisasi huruf pertama (pakai charAt + substring)
        String capFirst = Character.toUpperCase(first.charAt(0)) + first.substring(1);
        String capSecond = Character.toUpperCase(second.charAt(0)) + second.substring(1);
        System.out.println(capFirst + " " + capSecond);

        input.close();
    }
}

