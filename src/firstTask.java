import java.util.Scanner;

public class firstTask {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float pi = 3.14f;
        float radius = scanner.nextFloat();
        float result = pi * radius * radius;
        System.out.println(result);
        scanner.close();
    }
}