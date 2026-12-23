
import java.sql.*;
import java.util.Scanner;

class InsertStudent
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
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter number of students: ");
            int n = sc.nextInt();

            for(int i = 1; i <= n; i++)
            {
                System.out.print("Enter Roll No: ");
                int rollno = sc.nextInt();

                System.out.print("Enter Name: ");
                String name = sc.next();

                System.out.print("Enter Percentage: ");
                double percentage = sc.nextDouble();

                String sql = "INSERT INTO STUDENT VALUES("
                    + rollno + ",'" + name + "'," + percentage + ")";

                st.executeUpdate(sql);
            }

            System.out.println("Records inserted successfully!");

            st.close();
            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
