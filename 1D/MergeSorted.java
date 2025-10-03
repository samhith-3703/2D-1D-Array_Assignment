import java.util.*;

public class MergeSorted {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter n1 n2 followed by n1 elements then n2 elements:");
        int n1 = s.nextInt();
        int n2 = s.nextInt();
        int[] a = new int[n1];
        int[] b = new int[n2];
        for (int i = 0; i < n1; i++)
            a[i] = s.nextInt();
        for (int i = 0; i < n2; i++)
            b[i] = s.nextInt();
        int i = 0, j = 0;
        System.out.print("Merged: ");
        while (i < n1 || j < n2) {
            if (j == n2 || (i < n1 && a[i] <= b[j])) {
                System.out.print(a[i++] + " ");
            } else {
                System.out.print(b[j++] + " ");
            }
        }
    }
}
