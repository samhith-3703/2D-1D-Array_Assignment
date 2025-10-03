import java.util.*;

public class Print2D {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter r c followed by r*c integers:");
        int r = s.nextInt(), c = s.nextInt();
        int[][] a = new int[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                a[i][j] = s.nextInt();
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++)
                System.out.print(a[i][j] + " ");
            System.out.println();
        }
        for (int j = 0; j < c; j++) {
            for (int i = 0; i < r; i++)
                System.out.print(a[i][j] + " ");
            System.out.println();
        }
        System.out.println("Printed row-major and column-major above");
    }
}
