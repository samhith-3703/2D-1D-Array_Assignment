import java.util.*;

public class MultiplyMatrices {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter r1 c1 followed by r1*c1 elements then r2 c2 and r2*c2 elements:");
        int r1 = s.nextInt(), c1 = s.nextInt();
        int[][] a = new int[r1][c1];
        for (int i = 0; i < r1; i++)
            for (int j = 0; j < c1; j++)
                a[i][j] = s.nextInt();
        int r2 = s.nextInt(), c2 = s.nextInt();
        int[][] b = new int[r2][c2];
        for (int i = 0; i < r2; i++)
            for (int j = 0; j < c2; j++)
                b[i][j] = s.nextInt();
        int[][] c = new int[r1][c2];
        for (int i = 0; i < r1; i++)
            for (int j = 0; j < c2; j++)
                for (int k = 0; k < c1; k++)
                    c[i][j] += a[i][k] * b[k][j];
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++)
                System.out.print(c[i][j] + " ");
            System.out.println();
        }
        System.out.println("Product printed above");
    }
}
