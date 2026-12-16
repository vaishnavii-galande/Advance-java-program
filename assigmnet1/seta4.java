package Programs;
import java.sql.*;
import java.util.*;

public class a4 {
    public static void main(String[] args) {
        Connection con = null;
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("org.postgresql.Driver");
            System.out.println("Driver loaded successfully!!!");

            con = DriverManager.getConnection(
                "jdbc:postgresql://localhost/tybcs",
                "postgres", "");

            System.out.println("connection created successfully!!!");

            // Insert
            System.out.println("enter student roll no:");
            int rollno = sc.nextInt();

            System.out.println("enter student name:");
            String name = sc.next();

            System.out.println("enter student per:");
            float per = sc.nextFloat();

            PreparedStatement ps = con.prepareStatement(
                "insert into student values(?,?,?)");

            ps.setInt(1, rollno);
            ps.setString(2, name);
            ps.setFloat(3, per);

            int i = ps.executeUpdate();

            if(i > 0) {
                System.out.println("student record inserted");
            }

            // Update
            System.out.println("enter student update roll no:");
            int r = sc.nextInt();

            System.out.println("enter student updated per:");
            float p = sc.nextFloat();

            PreparedStatement ps1 = con.prepareStatement(
                "update student set per=? where rollno=?");

            ps1.setFloat(1, p);
            ps1.setInt(2, r);

            int j = ps1.executeUpdate();

            if(j > 0) {
                System.out.println("student record updated");
            }

            // Delete
            System.out.println("enter student delete roll no:");
            int r1 = sc.nextInt();

            PreparedStatement ps2 = con.prepareStatement(
                "delete from student where rollno=?");

            ps2.setInt(1, r1);

            int k = ps2.executeUpdate();

            if(k > 0) {
                System.out.println("student record deleted");
            }

            con.close();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}
