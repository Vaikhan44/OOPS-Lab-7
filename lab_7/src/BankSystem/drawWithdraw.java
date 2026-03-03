package BankSystem;
import java.util.Scanner;
public class drawWithdraw {
	//handle the xception of when amount of monet is less than zero and also for interest rate is less than zero or negative
	
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Principal Amount: ");
            double principal = sc.nextDouble();

            System.out.print("Enter Annual Interest Rate (in %): ");
            double rate = sc.nextDouble();

            System.out.print("Enter Number of Months: ");
            int months = sc.nextInt();

            if (principal < 0 || rate < 0 || months < 0) {
                throw new IllegalArgumentException("Values cannot be negative.");
            }

            double years = months / 12.0;
            double interest = principal * (rate / 100) * years;
            double balance = principal + interest;

            System.out.println("Total Interest: " + interest);
            System.out.println("Final Balance: " + balance);

        } catch (Exception e) {
            System.out.println("Invalid input! Please enter correct numeric values.");
        }
    }
}
