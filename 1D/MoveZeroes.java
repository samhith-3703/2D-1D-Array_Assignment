import java.util.*;

public class MoveZeroes {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter n followed by n integers:");
        int n = s.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++)
            a[i] = s.nextInt();
        int pos = 0;
        for (int v : a) {
            if (v != 0) {
                a[pos++] = v;
            }
        }
        while (pos < n) {
            a[pos++] = 0;
        }
        System.out.print("AfterMoveZeroes: ");
        for (int v : a)
            System.out.print(v + " ");
    }
}
