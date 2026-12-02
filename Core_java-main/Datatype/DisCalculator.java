import java.util.Scanner;

class DisCalculator {
    float disCalculator(float i, float s, float t, float n) {
        float d1 = 0.0f;
        float d2 = 0.0f;

        d1 = (i * (7.0f / 100.0f)) + (s * (3.0f / 100.0f)) + (t * (2.0f / 100.0f)) + (n * (1.0f / 100.0f));
        System.out.println("Discount 1:" + d1);
        float sum = i + s + t + n;
        if (sum <= 25000) {
            d2 = 0.0f;
        } else if (sum >= 25001 && sum <= 50000) {
            d2 = sum * (5.0f / 100.0f);
        } else if (sum >= 50001 && sum <= 100000) {
            d2 = sum * (7.0f / 100.0f);

        } else {
            d2 = sum * (10.0f / 100.0f);
        }
        System.out.println("Discount 2:" + d2);

        if (d1 > d2) {
            return d1;
        } else {
            return d2;
        }

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amt of iron");
        float i = sc.nextFloat();

        System.out.println("Enter the amt of steel");
        float s = sc.nextFloat();

        System.out.println("Enter the amt of Tungsten");
        float t = sc.nextFloat();

        System.out.println("Enter the amt of nikel");
        float n = sc.nextFloat();

        DisCalculator dis = new DisCalculator();

        System.out.println(dis.disCalculator(i, s, t, n));

    }

}
