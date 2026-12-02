
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Количество чисел: ");
        int n = sc.nextInt();

        System.out.print("Количество цифр p: ");
        int p = sc.nextInt();

        System.out.print("Сумма цифр k: ");
        int k = sc.nextInt();

        int count = 0;

        System.out.println("Введите числа:");

        for (int i = 0; i < n; i++) {
            int number = sc.nextInt();
            int temp = number;
            int sum = 0;
            int digits = 0;

            while (temp > 0) {
                sum += temp % 10;
                digits++;
                temp /= 10;
            }

            if (digits == p && sum == k) {
                System.out.println("Подходит: " + number);
                count++;
            }
        }

        System.out.println("Количество подходящих чисел: " + count);
        sc.close();
    }
}
