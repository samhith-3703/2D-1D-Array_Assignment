import java.util.*;

public class LargestSmallest {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter n followed by n integers:");
        int n = s.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++)
            a[i] = s.nextInt();
        int mx = a[0], mn = a[0];
        for (int v : a) {
            if (v > mx) {
                mx = v;
            }
            if (v < mn) {
                mn = v;
            }
        }
        System.out.println("Largest: " + mx);
        System.out.println("Smallest: " + mn);
    }
}
