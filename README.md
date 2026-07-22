Для удобства проверки ДЗ добавлю его в файл readme, сами файлы с заданием лежат в папке src
Самостоятельная работа выполнена в виде проекта, в котором классы выступают первым, вторым и третьим заданием соответственно

Задание 1
Напишите программу на языке Java, которая вычисляет площадь круга с заданным радиусом и выводит результат на экран.

Решение:
``` import java.util.Scanner;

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
``` 

Задание 2
Попросите пользователя ввести температуру в градусах Цельсия (тип данных double) и преобразуйте ее в градусы Фаренгейта, используя формулу F = (C * 9/5) + 32.

Решение:
``` import java.util.Scanner;

public class secondTask {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double celsius = scanner.nextDouble();
        double convertToFarenheit = (celsius * 9/5) + 32;
        System.out.println(convertToFarenheit);
        scanner.close();
    }
}
``` 

Задание 3
Попросите пользователя ввести длины трех сторон треугольника (тип данных double). Затем используйте полупериметр и формулу Герона для вычисления площади треугольника.

Решение:
``` import java.util.Scanner;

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
``` 
