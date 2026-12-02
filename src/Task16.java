
import java.util.Scanner;
import java.util.Random;

public class Task16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Введите размер матрицы: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Некорректный размер");
            return;
        }

        int[][] a = new int[n][n];

        System.out.println("1 - Ручной ввод");
        System.out.println("2 - Случайное заполнение");
        System.out.print("Выберите способ: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.println("Введите элементы матрицы:");

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    a[i][j] = sc.nextInt();
                }
            }
        } else if (choice == 2) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    a[i][j] = random.nextInt(21) - 10;
                }
            }
        } else {
            System.out.println("Неверный выбор");
            return;
        }

        System.out.println("Исходная матрица:");
        printMatrix(a);

        int min = a[0][0];
        int minRow = 0;
        int minCol = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (a[i][j] < min) {
                    min = a[i][j];
                    minRow = i;
                    minCol = j;
                }
            }
        }

        System.out.println("Минимальный элемент: " + min);

        System.out.print("Введите номер нужной строки: ");
        int row = sc.nextInt() - 1;

        System.out.print("Введите номер нужного столбца: ");
        int col = sc.nextInt() - 1;

        if (row < 0 || row >= n || col < 0 || col >= n) {
            System.out.println("Некорректная позиция");
            return;
        }

        for (int j = 0; j < n; j++) {
            int temp = a[minRow][j];
            a[minRow][j] = a[row][j];
            a[row][j] = temp;
        }

        for (int i = 0; i < n; i++) {
            int temp = a[i][minCol];
            a[i][minCol] = a[i][col];
            a[i][col] = temp;
        }

        System.out.println("Полученная матрица:");
        printMatrix(a);

        sc.close();
    }

    public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%5d", matrix[i][j]);
            }
            System.out.println();
        }
    }
}
