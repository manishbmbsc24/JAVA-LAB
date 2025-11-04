import java.util.Scanner;

public class Lab2_EmployeeInfo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        System.out.println("\nEmployee Details:");
        System.out.println("Name: " + name.toUpperCase());
        System.out.println("Department: " + dept);
        System.out.println("Salary: " + salary);

        // Command-line arguments demo
        if (args.length > 0) {
            System.out.println("\nBatch Update Info (via command-line args):");
            for (String arg : args)
                System.out.println(arg);
        }
    }
}
