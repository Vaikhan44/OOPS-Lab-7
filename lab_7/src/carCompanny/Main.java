package carCompanny;
import java.util.*;
public class Main {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Car Brand: ");
            String brand = sc.nextLine();

            System.out.print("Enter Max Speed: ");
            int speed = sc.nextInt();

            System.out.print("Enter Number of Seats: ");
            int seats = sc.nextInt();

            Car car = new Car(brand, speed, seats);
            car.maxSpeed();

        } catch (Exception e) {
            System.out.println("Invalid input!");
        }

        sc.close();
    }
}