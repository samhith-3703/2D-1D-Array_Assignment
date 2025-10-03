import java.util.*;

public class Duplicates {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter n followed by n integers:");
        int n = s.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++)
            a[i] = s.nextInt();
        Set<Integer> seen = new HashSet<>();
        Set<Integer> dup = new LinkedHashSet<>();
        for (int v : a) {
            if (!seen.add(v)) {
                dup.add(v);
            }
        }
        if (dup.isEmpty()) {
            System.out.println("Duplicates: None");
        } else {
            System.out.println("Duplicates:");
            for (int v : dup) {
                System.out.println(v);
            }
        }
    }
}
