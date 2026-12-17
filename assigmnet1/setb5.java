package Programs;
import java.sql.*;

public class c1 {
    public static void main(String args[]) {
        try {
            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost/tybcs",
                "postgres", "");

            con.setAutoCommit(false);

            Statement st = con.createStatement();

            // First Record
            st.executeUpdate(
                "INSERT INTO student VALUES(1,'Rahul',85)");

            con.commit();
            System.out.println("First Record Inserted");

            // Second Record
            st.executeUpdate(
                "INSERT INTO student VALUES(2,'Priya',92)");

            int marks = 92;

            if(marks == 92) {
                con.rollback();
                System.out.println("Second Record Rollback");
            }
            else {
                con.commit();
                System.out.println("Second Record Inserted");
            }

            con.close();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}
