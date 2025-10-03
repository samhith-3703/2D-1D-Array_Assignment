import java.util.*;

public class RowMax {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter r c followed by r*c integers:");
        int r = s.nextInt(), c = s.nextInt();
        int[][] a = new int[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                a[i][j] = s.nextInt();
        for (int i = 0; i < r; i++) {
            int mx = Integer.MIN_VALUE;
            for (int j = 0; j < c; j++)
                mx = Math.max(mx, a[i][j]);
            System.out.println(mx);
        }
        System.out.println("Row maxima printed above");
    }
}
