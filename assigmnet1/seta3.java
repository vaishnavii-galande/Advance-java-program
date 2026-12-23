
import java.sql.*;

class DisplayStudent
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

            Statement st = con.createStatement();

            String sql = "SELECT * FROM STUDENT";

            ResultSet rs = st.executeQuery(sql);

            while(rs.next())
            {
                System.out.println("Roll No: " + rs.getInt(1));
                System.out.println("Name: " + rs.getString(2));
                System.out.println("Percentage: " + rs.getDouble(3));
                System.out.println("-------------------");
            }

            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
