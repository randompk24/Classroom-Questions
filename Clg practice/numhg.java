import java.util.Scanner;

public class numhg {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int r = 2 * n - 1;

        for (int i = 1; i <= r; i++) {
            int d = Math.abs(n - i);

            for (int space = 1; space <= n - d - 1; space++) {
                System.out.print(" ");
            }

            int num = n - d;
            for (int j = 1; j <= d + 1; j++, num++) {
                System.out.print(num + " ");
            }
            System.out.println();
        }

    }

}
