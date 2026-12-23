
import java.sql.*;
import java.util.Scanner;

class SearchEmployee
{
    public static void main(String args[])
    {
        try
        {
            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/college",
                "postgres",
                "password"
            );

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            String sql = "SELECT * FROM Employee WHERE empid=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next())
            {
                System.out.println("Employee ID: " + rs.getInt(1));
                System.out.println("Name: " + rs.getString(2));
                System.out.println("Salary: " + rs.getDouble(3));
                System.out.println("Department: " + rs.getString(4));
            }
            else
            {
                System.out.println("Employee not found!");
            }

            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
