import java.util.*;

public class Symmetric {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter n followed by n*n integers:");
        int n = s.nextInt();
        int[][] a = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                a[i][j] = s.nextInt();
        boolean ok = true;
        for (int i = 0; i < n && ok; i++)
            for (int j = 0; j < n; j++)
                if (a[i][j] != a[j][i]) {
                    ok = false;
                    break;
                }
        System.out.println("Symmetric: " + (ok ? "YES" : "NO"));
    }
}
