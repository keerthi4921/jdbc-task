
import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/inventory_db",
                "root", "mysql@123");

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM products WHERE product_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            System.out.println(rows > 0 ?
                "Product deleted successfully" : "Product not found");

            System.out.println("Affected rows: " + rows);

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM products");

            System.out.println("Remaining Products:");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("product_id") + " " +
                    rs.getString("product_name") + " " +
                    rs.getString("category") + " " +
                    rs.getDouble("price") + " " +
                    rs.getInt("quantity"));
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}
