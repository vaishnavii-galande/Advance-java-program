
import java.sql.*;

class EmployeeNotInvestor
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

            String sql = "SELECT empname FROM EMP " +
                         "WHERE empname NOT IN " +
                         "(SELECT invname FROM INVESTOR)";

            ResultSet rs = st.executeQuery(sql);

            System.out.println("Employees who are not investors:");

            while(rs.next())
            {
                System.out.println(rs.getString("empname"));
            }

            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
