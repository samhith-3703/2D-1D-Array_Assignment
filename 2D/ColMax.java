import java.util.*;

public class ColMax {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter r c followed by r*c integers:");
        int r = s.nextInt(), c = s.nextInt();
        int[][] a = new int[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                a[i][j] = s.nextInt();
        for (int j = 0; j < c; j++) {
            int mx = Integer.MIN_VALUE;
            for (int i = 0; i < r; i++)
                mx = Math.max(mx, a[i][j]);
            System.out.println(mx);
        }
        System.out.println("Column maxima printed above");
    }
}
