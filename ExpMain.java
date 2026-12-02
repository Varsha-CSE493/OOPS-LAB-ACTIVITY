package exp7;
/*NAME:M.VARSHA*/
/*REGISTER NO:2117250020493*/
import java.util.InputMismatchException;
import java.util.Scanner;

public class ExpMain {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter dividend: ");
            int dividend = sc.nextInt();

            System.out.print("Enter divisor: ");
            int divisor = sc.nextInt();

            if (divisor == 0) {
                System.out.println("Cannot divide by zero");
            } else {
                int result = dividend / divisor;
                System.out.println("Result = " + result);
            }

        } catch (InputMismatchException e) {
            System.out.println("Invalid input");

        } catch (ArithmeticException e) {
        	

            System.out.println("Error: Division by zero is not allowed");

        } finally {
            System.out.println("Program execution completed");
            sc.close();
        }

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~"); 
        System.out.println("Name:M.Varsha");
        System.out.println("Reg.no:2117250020493");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~"); 

        }
}