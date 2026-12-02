
import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;
import java.util.stream.IntStream;

public class Task4Stream {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Введите размер матрицы: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Некорректный размер");
            return;
        }

        System.out.println("1 - Ручной ввод");
        System.out.println("2 - Случайное заполнение");
        System.out.print("Выберите способ: ");
        int choice = sc.nextInt();

        int[][] a;

        if (choice == 1) {
            System.out.println("Введите элементы матрицы:");
            a = IntStream.range(0, n)
                    .mapToObj(i -> IntStream.generate(sc::nextInt)
                            .limit(n)
                            .toArray())
                    .toArray(int[][]::new);
        } else if (choice == 2) {
            a = IntStream.range(0, n)
                    .mapToObj(i -> random.ints(n, -10, 11).toArray())
                    .toArray(int[][]::new);
        } else {
            System.out.println("Неверный выбор");
            return;
        }

        System.out.println("Исходная матрица:");
        printMatrix(a);

        int[][] b = Arrays.stream(a)
                .map(row -> IntStream.range(0, n)
                        .map(j -> row[n - 1 - j])
                        .toArray())
                .toArray(int[][]::new);

        System.out.println("Полученная матрица:");
        printMatrix(b);

        sc.close();
    }

    public static void printMatrix(int[][] matrix) {
        Arrays.stream(matrix).forEach(row -> {
            Arrays.stream(row).forEach(x -> System.out.printf("%5d", x));
            System.out.println();
        });
    }
}
