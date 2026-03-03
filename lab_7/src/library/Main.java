package library;
import java.util.Scanner;
public class Main {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Book ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Title: ");
            String title = sc.nextLine();

            System.out.print("Enter Author: ");
            String author = sc.nextLine();

            System.out.print("Enter Price: ");
            double price = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Period (Weekly/Monthly): ");
            String period = sc.nextLine();

            Periodical p = new Periodical(id, title, author, price, period);

            System.out.print("Enter New Price: ");
            double newPrice = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter New Period: ");
            String newPeriod = sc.nextLine();

            p.modify(newPrice, newPeriod);
            p.displayPeriodical();

        } catch (Exception e) {
            System.out.println("Invalid input!");
        }

        sc.close();
    }
}