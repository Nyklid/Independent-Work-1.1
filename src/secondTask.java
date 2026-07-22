import java.util.Scanner;

public class secondTask {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double celsius = scanner.nextDouble();
        double convertToFarenheit = (celsius * 9/5) + 32;
        System.out.println(convertToFarenheit);
        scanner.close();
    }
}
