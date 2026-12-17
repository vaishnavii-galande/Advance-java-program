package Programs;
import java.sql.*;
import java.util.*;

public class b4 {
    public static void main(String[] args) {
        try {
            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost/tybcs",
                "postgres", "");

            Scanner sc = new Scanner(System.in);

            Statement st = con.createStatement(
                ResultSet.TYPE_SCROLL_SENSITIVE,
                ResultSet.CONCUR_UPDATABLE);

            ResultSet rs = st.executeQuery(
                "SELECT * FROM student");

            // Update
            System.out.println("Enter Roll No to update:");
            int r = sc.nextInt();

            System.out.println("Enter New Name:");
            String name = sc.next();

            System.out.println("Enter New Marks:");
            int marks = sc.nextInt();

            while(rs.next()) {
                if(rs.getInt("rollno") == r) {
                    rs.updateString("name", name);
                    rs.updateInt("totalmarks", marks);
                    rs.updateRow();

                    System.out.println("Record Updated");
                    break;
                }
            }

            // Delete
            System.out.println("Enter Roll No to delete:");
            int d = sc.nextInt();

            rs.beforeFirst();

            while(rs.next()) {
                if(rs.getInt("rollno") == d) {
                    rs.deleteRow();
                    System.out.println("Record Deleted");
                    break;
                }
            }

            con.close();
            sc.close();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}
