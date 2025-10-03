import java.util.*;

public class PairSum {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter n target followed by n integers:");
        int n = s.nextInt();
        int target = s.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++)
            a[i] = s.nextInt();
        Set<Integer> seen = new HashSet<>();
        for (int v : a) {
            int need = target - v;
            if (seen.contains(need)) {
                System.out.println("Pair: " + need + " " + v);
                return;
            }
            seen.add(v);
        }
        System.out.println("Pair: NO");
    }
}
