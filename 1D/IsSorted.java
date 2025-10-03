import java.util.*;

public class IsSorted {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter n followed by n integers:");
        int n = s.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++)
            a[i] = s.nextInt();
        boolean ok = true;
        for (int i = 1; i < n; i++) {
            if (a[i] < a[i - 1]) {
                ok = false;
                break;
            }
        }
        System.out.println("IsSorted: " + (ok ? "YES" : "NO"));
    }
}
