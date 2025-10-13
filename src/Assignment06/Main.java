package Assignment06;
import java.sql.*;
import java.util.Scanner;

public class Main {


    private final String url = "jdbc:mysql://localhost:3306/student";
    private final String username = "root";
    private final String password = "2121996";

    public static void main(String[] args) {
        Main obj = new Main();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {

            System.out.println("1. Add Student");
            System.out.println("2. Show Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();


            switch (choice) {
                case 1:
                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Student Email: ");
                    String email = scanner.nextLine();

                    obj.addStudent(name, email);
                    break;

                case 2:
                    obj.showStudent();
                    break;

                case 3:
                    System.out.print("Enter Student ID to update: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter new Student Name: ");
                    name = scanner.nextLine();

                    System.out.print("Enter new Student Email: ");
                    email = scanner.nextLine();

                    obj.updateStudent(id, name, email);
                    break;

                case 4:
                    System.out.print("Enter Student ID to delete: ");
                    id = scanner.nextInt();
                    scanner.nextLine();
                    obj.deleteStudent(id);
                    break;

                case 5:
                    System.out.println("Bye");
                    break;

                default:
                    System.out.println("Invalid choice, please try again!");
                    break;
            }
        } while (choice != 5);

        scanner.close();
    }


    private void addStudent(String name, String email) {
        String sql = "INSERT INTO studentinfo (name, email) VALUES (?, ?)";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.executeUpdate();

            System.out.println("Student added successfully!");
        } catch (SQLException e) {
            System.out.println( e.getMessage());
        }
    }


    private void showStudent() {
        String sql = "SELECT * FROM studentinfo";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("email"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    private void updateStudent(int id, String name, String email) {
        String sql = "UPDATE studentinfo SET name=?, email=? WHERE id=?";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setInt(3, id);
            stmt.executeUpdate();

            System.out.println(" Student updated successfully!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    private void deleteStudent(int id) {
        String sql = "DELETE FROM studentinfo WHERE id=?";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

                System.out.println("Student deleted successfully!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
