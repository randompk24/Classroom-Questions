import java.util.Scanner;

public class arm {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int org = n;
        int temp = n;

        int count = 0;
        double sum = 0;

        for (; temp > 0; temp = temp / 10) {

            int digit = temp % 10;

            if (digit == 0) {
                count++;
            } else {
                count++;
            }

        }

        temp = n;

        for (; temp > 0; temp = temp / 10) {

            int dig = temp % 10;
            sum += Math.pow(dig, count);

        }

        if (sum == org) {
            System.out.println("Armstrong number");
        } else {
            System.out.println("Not a Armstrong Number");
        }

    }

}
