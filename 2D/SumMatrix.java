import java.util.*;

public class SumMatrix {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter r c followed by r*c integers:");
        int r = s.nextInt(), c = s.nextInt();
        long sum = 0;
        int[][] a = new int[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++) {
                a[i][j] = s.nextInt();
                sum += a[i][j];
            }
        System.out.println("Sum: " + sum);
    }
}
