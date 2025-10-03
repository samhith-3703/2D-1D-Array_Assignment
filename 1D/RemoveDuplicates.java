import java.util.*;

public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter n followed by n sorted integers:");
        int n = s.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++)
            a[i] = s.nextInt();
        int idx = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || a[i] != a[i - 1]) {
                a[idx++] = a[i];
            }
        }
        System.out.print("Unique: ");
        for (int i = 0; i < idx; i++)
            System.out.print(a[i] + " ");
    }
}
