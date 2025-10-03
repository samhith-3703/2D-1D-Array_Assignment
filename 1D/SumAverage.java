import java.util.*;

public class SumAverage {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter n followed by n integers:");
        int n = s.nextInt();
        long sum = 0;
        for (int i = 0; i < n; i++)
            sum += s.nextInt();
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + ((double) sum / n));
    }
}
