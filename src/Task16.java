
import java.util.Scanner;

public class Task16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Количество чисел: ");
        int n = sc.nextInt();

        System.out.println("Введите числа:");

        for (int i = 0; i < n; i++) {
            int number = sc.nextInt();
            int temp = number;
            int position = 1;
            int product = 1;

            while (temp > 0) {
                int digit = temp % 10;

                if (position % 2 == 0) {
                    product *= digit;
                }

                temp /= 10;
                position++;
            }

            if (position > 2) {
                System.out.println(number + " -> " + product);
            } else {
                System.out.println(number + " -> Нет четных позиций");
            }
        }

        sc.close();
    }
}
