package org.example.app;




import org.example.model.Employee;
import org.example.service.EmployeeService;

import java.util.List;
import java.util.Scanner;

public class EmployeeApp {

    public static void main(String[] args) {
        EmployeeService service = new EmployeeService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Employee CRUD Menu =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. View Employee By ID");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter First Name: ");
                    String fn = sc.nextLine();
                    System.out.print("Enter Last Name: ");
                    String ln = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter Gender: ");
                    String gender = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble(); sc.nextLine();
                    System.out.print("Enter Job Title: ");
                    String job = sc.nextLine();

                    service.addEmployee(new Employee(id, fn, ln, email, gender, salary, job));
                    System.out.println("✅ Employee added successfully!");
                }
                case 2 -> {
                    List<Employee> employees = service.getAllEmployees();
                    employees.forEach(System.out::println);
                }
                case 3 -> {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    Employee emp = service.getEmployeeById(id);
                    System.out.println(emp != null ? emp : "❌ Employee not found!");
                }
                case 4 -> {
                    System.out.print("Enter ID to update: ");
                    int id = sc.nextInt(); sc.nextLine();

                    System.out.print("Enter New First Name: ");
                    String fn = sc.nextLine();
                    System.out.print("Enter New Last Name: ");
                    String ln = sc.nextLine();
                    System.out.print("Enter New Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter New Gender: ");
                    String gender = sc.nextLine();
                    System.out.print("Enter New Salary: ");
                    double salary = sc.nextDouble(); sc.nextLine();
                    System.out.print("Enter New Job Title: ");
                    String job = sc.nextLine();

                    boolean updated = service.updateEmployee(id,
                            new Employee(id, fn, ln, email, gender, salary, job));

                    System.out.println(updated ? "✅ Employee updated!" : "❌ Employee not found!");
                }
                case 5 -> {
                    System.out.print("Enter ID to delete: ");
                    int id = sc.nextInt();
                    boolean deleted = service.deleteEmployee(id);
                    System.out.println(deleted ? "✅ Employee deleted!" : "❌ Employee not found!");
                }
                case 6 -> {
                    System.out.println("👋 Exiting application...");
                    sc.close();
                    System.exit(0);
                }
                default -> System.out.println("❌ Invalid choice!");
            }
        }
    }
}

