import java.util.Scanner;

public class numstrev {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int num = 1;
        int l = n * (n + 1);
        int temp = n;

        for (int i = 1; i <= n; i++) {

            for (int space = 1; space < i; space++) {
                System.out.print("  ");
            }

            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print(num + "*");
                num++;
            }

            int numb = l - temp + 1;
            for (int k = 1; k <= n - i + 1; k++) {
                System.out.print(numb + "*");
                numb++;
            }
            l -= temp;
            temp--;

            System.out.println();
        }
    }

}
