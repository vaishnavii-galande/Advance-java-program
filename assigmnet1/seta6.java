package Programs;
import java.sql.*;

public class a6 {
    public static void main(String[] args) {
        try {
            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost/tybcs",
                "postgres", "");

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM student");

            ResultSetMetaData rm = rs.getMetaData();

            int n = rm.getColumnCount();

            for(int i = 1; i <= n; i++) {
                System.out.println("Table Name: "
                    + rm.getTableName(i));

                System.out.println("Column Name: "
                    + rm.getColumnName(i));

                System.out.println("Data Type: "
                    + rm.getColumnTypeName(i));
            }

            con.close();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}
