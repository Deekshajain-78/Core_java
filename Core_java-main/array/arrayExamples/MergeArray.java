import java.util.Scanner;

public class MergeArray {
    static int[] mergeSortedArray(int ar1[], int ar2[]) {
        int i = 0, j = 0, k = 0;
        int res[] = new int[ar1.length + ar2.length];
        while (i < ar1.length && j < ar2.length) {
            if (ar1[i] < ar2[j]) {
                res[k] = ar1[i];
                i++;
                k++;
            } else {
                res[k] = ar2[j];
                j++;
                k++;
            }
        }
        // if the i aor j has more elements
        while (i < ar1.length) {
            res[k] = ar1[i];
            i++;
            k++;
        }
        while (j < ar2.length) {
            res[k] = ar2[j];
            j++;
            k++;
        }

        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ar1[] = { 3, 5, 9, 10, 12, 15 };
        int ar2[] = { 1, 6, 8 };
        int res[] = mergeSortedArray(ar1, ar2);
        for (int i = 0; i < res.length; i++) {
            System.out.print(res[i] + " ");
        }

    }
}
