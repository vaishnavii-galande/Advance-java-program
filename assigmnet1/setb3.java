package Programs;
import java.sql.*;

public class b3 {
    public static void main(String[] args) {
        try {
            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost/tybcs",
                "postgres", "");

            Statement st = con.createStatement(
                ResultSet.TYPE_SCROLL_INSENSITIVE,
                ResultSet.CONCUR_READ_ONLY);

            ResultSet rs = st.executeQuery(
                "SELECT * FROM employee");

            // Forward
            System.out.println("Forward:");
            while(rs.next()) {
                System.out.println(rs.getInt(1)+" "+
                    rs.getString(2)+" "+
                    rs.getFloat(3)+" "+
                    rs.getString(4));
            }

            // Backward
            System.out.println("Backward:");
            while(rs.previous()) {
                System.out.println(rs.getInt(1)+" "+
                    rs.getString(2)+" "+
                    rs.getFloat(3)+" "+
                    rs.getString(4));
            }

            // First
            rs.first();
            System.out.println("First Row:");
            System.out.println(rs.getInt(1)+" "+
                rs.getString(2)+" "+
                rs.getFloat(3)+" "+
                rs.getString(4));

            // Last
            rs.last();
            System.out.println("Last Row:");
            System.out.println(rs.getInt(1)+" "+
                rs.getString(2)+" "+
                rs.getFloat(3)+" "+
                rs.getString(4));

            // Specific Row
            rs.absolute(2);
            System.out.println("Specific Row:");
            System.out.println(rs.getInt(1)+" "+
                rs.getString(2)+" "+
                rs.getFloat(3)+" "+
                rs.getString(4));

            con.close();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}
