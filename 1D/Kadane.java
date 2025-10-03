import java.util.*;

public class Kadane {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter n followed by n integers:");
        int n = s.nextInt();
        long maxSoFar = Long.MIN_VALUE, maxEnding = 0;
        for (int i = 0; i < n; i++) {
            int x = s.nextInt();
            maxEnding = Math.max(x, maxEnding + x);
            maxSoFar = Math.max(maxSoFar, maxEnding);
        }
        System.out.println("MaxSubarraySum: " + maxSoFar);
    }
}
