import java.sql.*;
import java.util.Scanner;

public class Employe_Data_Record {
    // JDBC URL, username and password of MySQL server
    static final String URL = "jdbc:mysql://localhost:3306/employedb";
    static final String USER = "root";
    static final String PASS = "Ke$#@v2005";

    // Connection object
    static Connection conn;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Step 1: Connect to DB
            conn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println(" Database connected successfully!");

            // Menu
            while (true) {
                System.out.println("\n===== Employee DB Menu =====");
                System.out.println("1. Add Employee");
                System.out.println("2. View Employees");
                System.out.println("3. Update Employee");
                System.out.println("4. Delete Employee");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        addEmployee(sc);
                        break;
                    case 2:
                        viewEmployees();
                        break;
                    case 3:
                        updateEmployee(sc);
                        break;
                    case 4:
                        deleteEmployee(sc);
                        break;
                    case 5:
                        System.out.println(" Exiting...");
                        conn.close();
                        return;
                    default:
                        System.out.println(" Invalid choice!");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Add Employee
    static void addEmployee(Scanner sc) throws SQLException {
        sc.nextLine(); // buffer clear karega (important!)

        System.out.print("Enter name: ");
        String name = sc.nextLine(); // full name input (with spaces)

        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();

        String sql = "INSERT INTO employee(name, salary) VALUES (?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, name);
        stmt.setDouble(2, salary);
        stmt.executeUpdate();
        System.out.println(" Employee added!");
    }

    // View Employees
    static void viewEmployees() throws SQLException {
        String sql = "SELECT * FROM employee";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        System.out.println("\n--- Employee List ---");
        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id") +
                    ", Name: " + rs.getString("name") +
                    ", Salary: " + rs.getDouble("salary"));
        }
    }

    // Update Employee
    static void updateEmployee(Scanner sc) throws SQLException {
        System.out.print("Enter employee ID to update: ");
        int id = sc.nextInt();
        System.out.print("Enter new salary: ");
        double salary = sc.nextDouble();

        String sql = "UPDATE employee SET salary=? WHERE id=?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setDouble(1, salary);
        stmt.setInt(2, id);
        int rows = stmt.executeUpdate();

        if (rows > 0) System.out.println(" Employee updated!");
        else System.out.println(" Employee not found!");
    }

    // Delete Employee
    static void deleteEmployee(Scanner sc) throws SQLException {
        System.out.print("Enter employee ID to delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM employee WHERE id=?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        int rows = stmt.executeUpdate();

        if (rows > 0) System.out.println(" Employee deleted!");
        else System.out.println(" Employee not found!");
    }
}
