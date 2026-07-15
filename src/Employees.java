import java.util.Scanner;
import java.util.UUID;

public class Employees extends Showroom implements utility {

    String emp_id;
    String emp_name;
    int emp_age;
    String emp_department;

    Scanner sc = new Scanner(System.in);

    @Override
    public void set_details() {

        UUID uuid = UUID.randomUUID();
        emp_id = String.valueOf(uuid);

        System.out.print("Employee Name: ");
        emp_name = sc.nextLine();

        System.out.print("Employee Age: ");
        emp_age = sc.nextInt();
        sc.nextLine();

        System.out.print("Employee Department: ");
        emp_department = sc.nextLine();

        System.out.print("Showroom Name: ");
        showroom_name = sc.nextLine();
    }

    @Override
    public void get_details() {
        System.out.println("ID: " + emp_id);
        System.out.println("Name: " + emp_name);
        System.out.println("Age: " + emp_age);
        System.out.println("Department: " + emp_department);
        System.out.println("Showroom: " + showroom_name);
    }
}