
import java.util.*;

public class SeriesSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int sum = 0;
        int termSum = 0;

        for (int i = 1; i <= n; i++) {
            termSum = 0;

            for (int j = 1; j <= i; j++) {
                termSum += j * j;
            }

            sum += termSum;
        }

        System.out.println(sum);
        sc.close();
    }
}
