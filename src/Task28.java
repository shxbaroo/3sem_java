
import java.util.Scanner;

public class Task28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Количество чисел: ");
        int n = sc.nextInt();

        System.out.println("Введите числа:");

        for (int i = 0; i < n; i++) {
            int number = sc.nextInt();
            int temp = number;
            int sum = 0;

            while (temp > 0) {
                sum += temp % 10;
                temp /= 10;
            }

            if (sum % 2 == 0) {
                int first = number;
                int last = number % 10;
                long divisor = 1;

                while (first >= 10) {
                    first /= 10;
                    divisor *= 10;
                }

                long result = number;

                if (divisor > 1) {
                    long middle = number % divisor / 10;
                    result = last * divisor + middle * 10 + first;
                }

                System.out.println(number + " -> " + result);
            }
        }

        sc.close();
    }
}
