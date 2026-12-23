
import java.sql.*;

public class c2 {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/postgres",
                "postgres",
                "root"
            );

            con.setAutoCommit(false);

            Statement st = con.createStatement();

            
            st.executeUpdate(
                "INSERT INTO Employee VALUES (101, 'Rahul', 25000)"
            );
            System.out.println("Record inserted successfully.");

            
            Savepoint sp = con.setSavepoint("SP1");
            System.out.println("Savepoint created.");

            
            st.executeUpdate(
                "UPDATE Employee SET salary = 30000 WHERE empid = 101"
            );
            System.out.println("Record updated successfully.");

            
            con.rollback(sp);
            System.out.println("Rollback to savepoint successful.");

            
            con.commit();
            System.out.println("Transaction committed.");

            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}
