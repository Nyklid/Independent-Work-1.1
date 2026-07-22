import java.util.Scanner;

public class thirdTask {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите длину первой стороны треугольника:");
        double firstSideOfTriangle = scanner.nextDouble();
        System.out.print("Введите длину второй стороны треугольника:");
        double secondSideOfTriangle = scanner.nextDouble();
        System.out.print("Введите длину третьей стороны треугольника:");
        double thirdSideOfTriangle = scanner.nextDouble();

        double halfPerimeter = (firstSideOfTriangle + secondSideOfTriangle + thirdSideOfTriangle)/2;
        double heronsFormule = Math.sqrt(halfPerimeter * (halfPerimeter - firstSideOfTriangle) * (halfPerimeter - secondSideOfTriangle) * (halfPerimeter - thirdSideOfTriangle));
        System.out.println(heronsFormule);
        scanner.close();
    }
}
