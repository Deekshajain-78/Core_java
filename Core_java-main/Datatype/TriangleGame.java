import java.util.Scanner;

public class TriangleGame {
    static void triangleGame(int a, int b, int c) {
        if ((a + b + c) == 180) {
            if (a == 60 && b == 60 && c == 60) {
                System.out.println("3rd prize");
            } else if (a == 90 || b == 90 || c == 90) {
                System.out.println("2nd prize");
            } else {
                System.out.println("1st prize");
            }
        } else {
            System.out.println("No prize");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the 1st side of traingle");
        int a = sc.nextInt();
        System.out.println("Enter the 2nd side of traingle");
        int b = sc.nextInt();
        System.out.println("Enter the 3rd side of traingle");
        int c = sc.nextInt();
        triangleGame(a, b, c);
    }

}
