package School;
import java.util.Scanner;
public class StudentTest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Subject: ");
            String subject = sc.nextLine();

            System.out.print("Enter Roll No: ");
            int roll = sc.nextInt();

            Student s = new Student(name, subject, roll);
            s.displayStudent();

        } catch (Exception e) {
            System.out.println("Invalid input!");
        }

        sc.close();
    }
}
