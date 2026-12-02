
import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.IntStream;

public class Task16Stream {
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

        int minIndex = IntStream.range(0, n)
                .boxed()
                .flatMap(i -> IntStream.range(0, n)
                        .mapToObj(j -> i * n + j))
                .min(Comparator.comparingInt(index -> a[index / n][index % n]))
                .orElseThrow();

        int minRow = minIndex / n;
        int minCol = minIndex % n;

        System.out.println("Минимальный элемент: " + a[minRow][minCol]);

        System.out.print("Введите номер нужной строки: ");
        int row = sc.nextInt() - 1;

        System.out.print("Введите номер нужного столбца: ");
        int col = sc.nextInt() - 1;

        if (row < 0 || row >= n || col < 0 || col >= n) {
            System.out.println("Некорректная позиция");
            return;
        }

        int[] tempRow = a[minRow];
        a[minRow] = a[row];
        a[row] = tempRow;

        Arrays.stream(a).forEach(currentRow -> {
            int temp = currentRow[minCol];
            currentRow[minCol] = currentRow[col];
            currentRow[col] = temp;
        });

        System.out.println("Полученная матрица:");
        printMatrix(a);

        sc.close();
    }

    public static void printMatrix(int[][] matrix) {
        Arrays.stream(matrix).forEach(row -> {
            Arrays.stream(row).forEach(x -> System.out.printf("%5d", x));
            System.out.println();
        });
    }
}
