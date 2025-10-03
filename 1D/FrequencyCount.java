import java.util.*;

public class FrequencyCount {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter n followed by n integers:");
        int n = s.nextInt();
        Map<Integer, Integer> m = new LinkedHashMap<>();
        for (int i = 0; i < n; i++) {
            int x = s.nextInt();
            m.put(x, m.getOrDefault(x, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> e : m.entrySet())
            System.out.println(e.getKey() + " -> " + e.getValue());
    }
}
