package Programs;
import java.sql.*;

public class a5 {
    public static void main(String[] args) {
        try {
            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost/tybcs",
                "postgres", "");

            DatabaseMetaData dm = con.getMetaData();

            System.out.println("Database Product Name:");
            System.out.println(dm.getDatabaseProductName());

            System.out.println("Driver Name:");
            System.out.println(dm.getDriverName());

            System.out.println("List of Tables:");

            ResultSet rs = dm.getTables(
                null, null, "%", new String[]{"TABLE"});

            while(rs.next()) {
                System.out.println(rs.getString("TABLE_NAME"));
            }

            con.close();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}
