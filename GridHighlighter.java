import java.util.*;

public class GridHighlighter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        int[] evens = {2,4,6,8,10,12,14,16,18,20};

        int n;
        while (true) {
            System.out.print("Enter array size (for NxN array): ");
            try {
                n = Integer.parseInt(sc.nextLine());
                if (n >= 2 && n <= 20) break;
            } catch (Exception e) {}
            System.out.println("Invalid input. Enter a number between 2 and 20.");
        }

        int[][] grid = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = evens[r.nextInt(evens.length)];

        System.out.println("\nGenerated 2D array:\n");
        printHeader(n);
        printLine(n);

        for (int i = 0; i < n; i++) {
            System.out.printf("%02d ", i);
            for (int j = 0; j < n; j++)
                System.out.printf("| %2d ", grid[i][j]);
            System.out.println("|");
            printLine(n);
        }

        int x;
        while (true) {
            System.out.print("\nEnter a number to highlight (even number 2–20): ");
            try {
                x = Integer.parseInt(sc.nextLine());
                if (x % 2 == 0 && x >= 2 && x <= 20) break;
            } catch (Exception e) {}
            System.out.println("Invalid even number.");
        }

        System.out.println("\nArray with " + x + " highlighted:\n");
        printHeader(n);
        printLine(n);

        int count = 0;
        for (int i = 0; i < n; i++) {
            System.out.printf("%02d ", i);
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == x) {
                    System.out.print("|[" + x + "]");
                    count++;
                } else {
                    System.out.printf("| %2d ", grid[i][j]);
                }
            }
            System.out.println("|");
            printLine(n);
        }

        System.out.println("\nNumber " + x + " appeared " + count + " time(s)");
    }

    static void printHeader(int n) {
        System.out.print("    ");
        for (int i = 0; i < n; i++)
            System.out.printf("%02d  ", i);
        System.out.println();
    }

    static void printLine(int n) {
        System.out.print("   ");
        for (int i = 0; i < n; i++)
            System.out.print("+----");
        System.out.println("+");
    }
}
