
import java.sql.*;
import java.util.Scanner;

public class Main4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/company_db",
                "root", "mysql@123");

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();

            String sql = "UPDATE employees SET salary=? WHERE employee_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Salary updated successfully");
            } else {
                System.out.println("Employee not found");
            }

            System.out.println("Affected rows: " + rows);

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}
