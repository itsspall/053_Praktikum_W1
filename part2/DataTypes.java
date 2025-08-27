package part2;
import java.util.Scanner;

//kode ini dibuat sebagai validasi value integer antara byte, short, int atau long berdasarkan input integer
public class DataTypes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Masukkan angka: ");
        int input = scanner.nextInt();
        
        for (int i = 0; i < input; i++) {
            try {
                long value = scanner.nextLong();
                System.out.println(" can be fitted in:");

                if (value >= Byte.MIN_VALUE && value <= Byte.MAX_VALUE)
                    System.out.println("* byte");
                if (value >= Short.MIN_VALUE && value <= Short.MAX_VALUE)
                    System.out.println("* short");
                if (value >= Integer.MIN_VALUE && value <= Integer.MAX_VALUE)
                    System.out.println("* int");
                if (value >= Long.MIN_VALUE && value <= Long.MAX_VALUE)
                    System.out.println("* long");
            } catch (Exception e) {
                System.out.println(scanner.next() + " can't be fitted anywhere.");
            }
        } scanner.close();
    }
}
