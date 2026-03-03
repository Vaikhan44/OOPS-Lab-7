package coursePackage;
import java.util.Scanner;
public class CourseTest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        Course[] courses = new Course[5];

        try {
            for (int i = 0; i < 5; i++) {
                System.out.println("Enter details for Course " + (i + 1));

                System.out.print("ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Description: ");
                String desc = sc.nextLine();

                System.out.print("Duration (months): ");
                int dur = sc.nextInt();

                System.out.print("Fees: ");
                double fees = sc.nextDouble();

                courses[i] = new Course(id, desc, dur, fees);
            }

            for (Course c : courses) {
                c.getData();
            }

        } catch (Exception e) {
            System.out.println("Invalid input!");
        }

        sc.close();
    }
}
