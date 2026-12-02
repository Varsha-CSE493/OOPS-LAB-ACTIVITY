package varsham;
import java.util.Scanner;

public class PrimeEx {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            String input = sc.nextLine().trim();
            String[] values = input.split("\\s+");

            // Single number
            if (values.length == 1) {

                int n = Integer.parseInt(values[0]);

                if (n <= 1) {
                    System.out.println(n + " is Not Prime");
                } 
                else {

                    boolean primeN = true;

                    for (int i = 2; i <= n / 2; i++) {

                        if (n % i == 0) {
                            primeN = false;
                            break;
                        }
                    }

                    if (primeN)
                        System.out.println(n + " is Prime");
                    else
                        System.out.println(n + " is Not Prime");
                }
            }

            // Two numbers - range
            else if (values.length == 2) {

                int start = Integer.parseInt(values[0]);
                int end = Integer.parseInt(values[1]);

                System.out.print("Prime numbers between "
                        + start + " and " + end + ":");

                for (int n = start; n <= end; n++) {

                    if (n <= 1)
                        continue;

                    boolean primeN = true;

                    for (int i = 2; i <= n / 2; i++) {

                        if (n % i == 0) {
                            primeN = false;
                            break;
                        }
                    }

                    if (primeN)
                        System.out.print(n + " ");
                }
            }

        } catch (Exception e) {

            System.out.println(
                "Invalid input! Please enter a valid integer."
            );
        }
        System.out.print ("\n~~~~~~~~~~~~~~~~~~~~~\n");
	    System.out.print ("NAME:YOGASH ELUMALAI \n");
	    System.out.print ("REG.NO:2117250020525\n");
	    System.out.print ("~~~~~~~~~~~~~~~~~~~~~\n");
	}

}


