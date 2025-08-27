package part2;
public class FloatingPoint {
    public static void main(String[] args) {
        double x = 92.98;
        long rounded = Math.round(x);
        int nx = (int) rounded;

        System.out.println("Original value: " + x);
        System.out.println("Rounded value: " + rounded);
        System.out.println("Rounded value cast to int: " + nx);
    }
}

