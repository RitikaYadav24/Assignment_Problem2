import java.util.*;

public class Problem2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");

        int n = sc.nextInt();

        long[] arr = new long[n];
        System.out.print("Enter the elems of array: ");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLong();
        }
        System.out.print("Enter the integer K: ");

        long k = sc.nextLong();

        sc.close();

        if (k == 0) {

            boolean same = true;

            for (int i = 1; i < n; i++) {
                if (arr[i] != arr[0]) {
                    same = false;
                    break;
                }
            }

            if (same) {
                System.out.println(0);
            } else {
                System.out.println(-1);
            }

            return;
        }

        long rem = arr[0] % k;

        for (int i = 1; i < n; i++) {

            if (arr[i] % k != rem) {
                System.out.println(-1);
                return;
            }
        }

        Arrays.sort(arr);

        long target = arr[n / 2];

        long operations = 0;

        for (int i = 0; i < n; i++) {
            operations += Math.abs(arr[i] - target) / k;
        }

        System.out.println(operations);
    }
}
