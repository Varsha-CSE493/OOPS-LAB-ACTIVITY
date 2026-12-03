package exp3;

/*S.VIGNESH 2117250020508*/

import java.util.Scanner;

public class FibEx {

    static int fibonacci(int n) {
        if (n == 0)
            return 0;
        else if (n == 1)
            return 1;
        else
            return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {

        Scanner obj = new Scanner(System.in);

        int n = obj.nextInt();

        if (n <= 0) {
            System.out.print("Invalid Input");
        }
        else {
            for (int i = 0; i < n; i++) {
                System.out.print(fibonacci(i));
                System.out.print(" ");
            }
        }

        System.out.println("\n~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Name: M.VARSHA");
        System.out.println("Reg. no: 2117250020493");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~");
        obj.close();
    }
}
