import java.util.*;

public class SaddlePoint {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter r c followed by r*c integers:");
        int r = s.nextInt(), c = s.nextInt();
        int[][] a = new int[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                a[i][j] = s.nextInt();
        for (int i = 0; i < r; i++) {
            int minCol = 0;
            for (int j = 1; j < c; j++)
                if (a[i][j] < a[i][minCol])
                    minCol = j;
            boolean saddle = true;
            for (int ii = 0; ii < r; ii++)
                if (a[ii][minCol] > a[i][minCol])
                    saddle = false;
            if (saddle) {
                System.out.println("Saddle: " + a[i][minCol]);
                return;
            }
        }
        System.out.println("Saddle: NO");
    }
}
