
import java.io.*;
import java.util.*;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    int getId() {
        return id;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
        System.out.println("--------------------");
    }

    String toFileString() {
        return id + "," + name + "," + department + "," + salary;
    }
}

public class EmployeeManagementSystem {

    static ArrayList<Employee> employees = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void addEmployee() {
        try {
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(sc.nextLine());

            for (Employee e : employees) {
                if (e.getId() == id) {
                    System.out.println("Employee ID already exists!");
                    return;
                }
            }

            System.out.print("Enter Name: ");
            String name = sc.nextLine().trim();

            System.out.print("Enter Department: ");
            String department = sc.nextLine().trim();

            System.out.print("Enter Salary: ");
            double salary = Double.parseDouble(sc.nextLine());

            if (id <= 0 || name.isEmpty() ||
                department.isEmpty() || salary <= 0) {
                throw new IllegalArgumentException("Invalid employee details.");
            }

            employees.add(new Employee(id, name, department, salary));

            System.out.println("Employee added successfully!");

        }
        catch (NumberFormatException e) {
            System.out.println("Please enter valid numeric values.");
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    static void displayEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employee records found.");
            return;
        }

        for (Employee e : employees) {
            e.display();
        }
    }

    static void saveEmployees() {
        try {
            FileWriter writer = new FileWriter("employees.txt");

            for (Employee e : employees) {
                writer.write(e.toFileString() + "\n");
            }

            writer.close();

            System.out.println("Employee data saved successfully!");
        }
        catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    static void loadEmployees() {
        try {
            File file = new File("employees.txt");

            if (!file.exists()) {
                System.out.println("Employee file not found.");
                return;
            }

            ArrayList<Employee> loaded = new ArrayList<>();
            HashSet<Integer> ids = new HashSet<>();

            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] data = line.split(",", -1);

                if (data.length != 4) {
                    throw new IllegalArgumentException("Invalid file record.");
                }

                int id = Integer.parseInt(data[0]);
                double salary = Double.parseDouble(data[3]);

                if (id <= 0 || salary <= 0 ||
                    data[1].isEmpty() || data[2].isEmpty() ||
                    !ids.add(id)) {
                    throw new IllegalArgumentException("Invalid employee record.");
                }

                loaded.add(new Employee(id, data[1], data[2], salary));
            }

            reader.close();

            employees.clear();
            employees.addAll(loaded);

            System.out.println("Employee data loaded successfully!");
        }
        catch (IOException | IllegalArgumentException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        int choice = 0;

        do {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Save Employees");
            System.out.println("4. Load Employees");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        addEmployee();
                        break;

                    case 2:
                        displayEmployees();
                        break;

                    case 3:
                        saveEmployees();
                        break;

                    case 4:
                        loadEmployees();
                        break;

                    case 5:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
            catch (NumberFormatException e) {
                System.out.println("Enter a valid menu number.");
            }

        } while (choice != 5);

        sc.close();
    }
}
