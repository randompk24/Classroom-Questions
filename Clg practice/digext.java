import java.util.Scanner;

public class digext {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int num = 0;
        int rev = 0;

        for (; n > 0; n = n / 10) {
            int digit = n % 10;

            rev = rev * 10 + digit;

        }

        for (; rev > 0; rev = rev / 10) {

            int dig = rev % 10;

            num = dig;

            System.out.println(num);
        }

    }

}
