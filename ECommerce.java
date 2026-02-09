import java.sql.*;
import java.util.Scanner;

public class ECommerce {

    static final String URL = "jdbc:mysql://localhost:3306/project";
    static final String Uname = "root";
    static final String Upass = "Dbms@2005";

    public static void main(String args[]) {

        Connection con = null;
        PreparedStatement ps = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(URL, Uname, Upass);

            Scanner sc = new Scanner(System.in);

            int ch;

            do {
                System.out.println("\n--- MENU ---");
                System.out.println("1. Insert Customer");
                System.out.println("2. Display Customers");
                System.out.println("3. Delete Customer");
                System.out.println("4. Display Orders (3 Tables)");
                System.out.println("5. Exit");

                System.out.print("Enter choice: ");
                ch = sc.nextInt();

                switch (ch) {

                    case 1:

                        System.out.print("Enter Customer Id: ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine();

                        String insertSQL =
                                "INSERT INTO customer(Id,name) VALUES(?,?)";

                        ps = con.prepareStatement(insertSQL);

                        ps.setInt(1, id);
                        ps.setString(2, name);

                        ps.executeUpdate();

                        System.out.println("Customer Inserted");

                        break;

                    case 2:

                        String selectSQL = "SELECT * FROM customer";

                        ps = con.prepareStatement(selectSQL);

                        ResultSet rs = ps.executeQuery();

                        System.out.println("\nID   Name");

                        while (rs.next()) {
                            System.out.println(
                                    rs.getInt("Id") + "   " +
                                            rs.getString("name")
                            );
                        }

                        break;
                    case 3:

                        System.out.print("Enter Id to Delete: ");
                        int did = sc.nextInt();

                        String deleteSQL =
                                "DELETE FROM customer WHERE Id=?";

                        ps = con.prepareStatement(deleteSQL);

                        ps.setInt(1, did);

                        ps.executeUpdate();

                        System.out.println("Customer Deleted");

                        break;
                    case 4:

                        String joinSQL =

                                "SELECT c.Id, c.name, p.pname, p.price, o.Order_Date " +
                                        "FROM customer c " +
                                        "INNER JOIN product p ON c.Id = p.PId " +
                                        "INNER JOIN orders o ON c.Id = o.OId";

                        ps = con.prepareStatement(joinSQL);

                        ResultSet rs2 = ps.executeQuery();

                        System.out.println("\nID Name Product Price Date");

                        while (rs2.next()) {

                            System.out.println(
                                    rs2.getInt("Id") + " " +
                                            rs2.getString("name") + " " +
                                            rs2.getString("pname") + " " +
                                            rs2.getDouble("price") + " " +
                                            rs2.getDate("Order_Date")
                            );
                        }

                        break;

                    case 5:
                        System.out.println("Thank You!");
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice");
                }

            } while (true);

        } catch (Exception e) {
            e.printStackTrace();
        }

        finally {

            try {

                if (ps != null)
                    ps.close();

                if (con != null)
                    con.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
