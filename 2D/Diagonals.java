import java.util.*;

public class Diagonals {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter n followed by n*n integers:");
        int n = s.nextInt();
        int[][] a = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                a[i][j] = s.nextInt();
        for (int i = 0; i < n; i++)
            System.out.println(a[i][i]);
        for (int i = 0; i < n; i++)
            System.out.println(a[i][n - 1 - i]);
        System.out.println("Diagonals printed above");
    }
}
