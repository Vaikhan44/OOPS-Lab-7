package BaseDebugging;
import java.util.Scanner;
public class ProjectTest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter class type (A/B): ");
            String choice = sc.nextLine();

            BaseClass obj;

            if (choice.equalsIgnoreCase("A")) {
                obj = new ClassA();
                obj.debug();
            } 
            else if(choice.equalsIgnoreCase("B")){
                obj = new ClassB();
                obj.debug();
            }
            
            

        } catch (Exception e) {
            System.out.println("Invalid choice!");
        }

        sc.close();
    }
}