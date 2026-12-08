
import java.sql.*;
import java.util.Scanner;

public class Main1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_db",
                "root", "mysql@123");

            String sql = "INSERT INTO students(student_name,email,department,marks) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            for (int i = 1; i <= 5; i++) {
                System.out.println("Enter Student Details:");

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Department: ");
                String dept = sc.nextLine();

                System.out.print("Marks: ");
                double marks = sc.nextDouble();
                sc.nextLine();

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, dept);
                ps.setDouble(4, marks);

                int rows = ps.executeUpdate();

                System.out.println(rows > 0 ?
                    "Student inserted successfully" : "Insertion failed");
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}
