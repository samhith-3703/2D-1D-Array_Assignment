import java.util.*;

public class StaircaseSearch {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter r c followed by r*c integers then key:");
        int r = s.nextInt(), c = s.nextInt();
        int[][] a = new int[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                a[i][j] = s.nextInt();
        int key = s.nextInt();
        int i = 0, j = c - 1;
        boolean found = false;
        while (i < r && j >= 0) {
            if (a[i][j] == key) {
                found = true;
                break;
            }
            if (a[i][j] > key) {
                j--;
            } else {
                i++;
            }
        }
        System.out.println(found ? "Found" : "NotFound");
    }
}
