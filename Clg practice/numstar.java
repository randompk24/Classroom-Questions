import java.util.Scanner;

public class numstar {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int mid = (n + 1) / 2;

        for (int i = 1; i <= n; i++){
            int d = Math.abs(mid - i);

            for (int space = 1; space <= d; space++){
                System.out.print(" ");
            }

            int num = 1;
            for (int j = 1; j <= 2 * (mid - d) - 1; j++){

                if (j % 2 != 0){
                    System.out.print(num);
                    num++;
                } else {
                    System.out.print("*");
                }

            }

            System.out.println();

        }
    }
    
}
