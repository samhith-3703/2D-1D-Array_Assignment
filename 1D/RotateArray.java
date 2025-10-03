import java.util.*;

public class RotateArray {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter n k dir(0=left,1=right) followed by n integers:");
        int n = s.nextInt();
        int k = s.nextInt();
        int dir = s.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++)
            a[i] = s.nextInt();
        k = ((k % n) + n) % n;
        if (dir != 0) {
            k = n - k;
        }
        reverse(a, 0, k - 1);
        reverse(a, k, n - 1);
        reverse(a, 0, n - 1);
        System.out.print("Rotated: ");
        for (int v : a)
            System.out.print(v + " ");
    }

    static void reverse(int[] a, int i, int j) {
        while (i < j) {
            int t = a[i];
            a[i] = a[j];
            a[j] = t;
            i++;
            j--;
        }
    }
}
