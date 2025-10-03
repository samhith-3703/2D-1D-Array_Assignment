import java.util.*;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter n then n-1 numbers from 1..n:");
        int n = s.nextInt();
        boolean[] seen = new boolean[n + 1];
        for (int i = 0; i < n - 1; i++) {
            seen[s.nextInt()] = true;
        }
        for (int i = 1; i <= n; i++) {
            if (!seen[i]) {
                System.out.println("Missing: " + i);
                break;
            }
        }
    }
}
