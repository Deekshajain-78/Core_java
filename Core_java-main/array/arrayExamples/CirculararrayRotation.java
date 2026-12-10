
import java.util.Scanner;

public class CirculararrayRotation {

    static int[] circularArrayRotation(int a[], int k, int q[]) {

        int res[] = new int[q.length];
        int b[] = new int[a.length];

        for (int i = 0; i < a.length; i++) {
            b[(i + k) % a.length] = a[i];
        }

        for (int i = 0; i < q.length; i++) {
            res[i] = b[q[i]];
        }

        return res;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();
        int queries = sc.nextInt();

        int a[] = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int q[] = new int[queries];

        for (int i = 0; i < queries; i++) {
            q[i] = sc.nextInt();
        }

        int result[] = circularArrayRotation(a, k, q);

        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i]);
        }

        sc.close();
    }
}
