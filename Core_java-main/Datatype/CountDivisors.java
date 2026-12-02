package Datatype;

import java.util.Scanner;

public class CountDivisors {
    static int countDivisors(int l, int r, int k) {
        int Count = 0;
        for (int i = l; i <= r; i++) {
            if (i % k == 0) {

                Count++;
            }
        }
        return Count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of l");
        int l = sc.nextInt();
        System.out.println("Enter value of r");
        int r = sc.nextInt();
        System.out.println("Enter the value of k");
        int k = sc.nextInt();
        System.out.println(countDivisors(l, r, k));
    }

}
