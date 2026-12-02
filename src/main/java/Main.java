import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Количество комплексных чисел: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Некорректное количество");
            sc.close();
            return;
        }

        Complex[] numbers = new Complex[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Комплексное число № " + (i + 1));
            System.out.println("Действительная часть:");
            Rational real = readFraction(sc);
            System.out.println("Мнимая часть:");
            Rational imaginary = readFraction(sc);
            numbers[i] = new Complex(real, imaginary);
        }

        System.out.println("Введённые числа:");
        for (Complex number : numbers) {
            System.out.println(number);
        }

        System.out.println("Сумма: " + sum(numbers));
        System.out.println("Произведение: " + product(numbers));
        sc.close();
    }

    public static Rational readFraction(Scanner sc) {
        while (true) {
            System.out.print("Введите числитель и знаменатель: ");
            BigInteger numerator = sc.nextBigInteger();
            BigInteger denominator = sc.nextBigInteger();
            if (denominator.signum() != 0) {
                return new Rational(numerator, denominator);
            }
            System.out.println("Знаменатель не может быть нулём");
        }
    }

    public static Complex sum(Complex[] numbers) {
        Complex result = new Complex(new Rational(0), new Rational(0));
        for (Complex number : numbers) {
            result = result.add(number);
        }
        return result;
    }

    public static Complex product(Complex[] numbers) {
        Complex result = new Complex(new Rational(1), new Rational(0));
        for (Complex number : numbers) {
            result = result.multiply(number);
        }
        return result;
    }
}
