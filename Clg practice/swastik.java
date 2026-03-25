import java.util.Scanner;

public class swastik {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int mid = (n + 1) / 2;

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n; j++) {
                if (i == mid || j == mid || i <= mid && j == 1 || i >= mid && j == n 
                    || i == 1 && j >= mid || i == n && j <= mid) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }
    }

}
