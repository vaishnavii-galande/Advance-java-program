package Programs;
import java.sql.*;
import java.util.*;

public class a1 {
    public static void main(String[] args) {
        try {
            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost/tybcs",
                "postgres", "");

            Scanner sc = new Scanner(System.in);
            int ch;

            do {
                System.out.println("\n1.Insert");
                System.out.println("2.Modify");
                System.out.println("3.Delete");
                System.out.println("4.Search");
                System.out.println("5.View All");
                System.out.println("6.Exit");

                System.out.println("Enter your choice:");
                ch = sc.nextInt();

                switch(ch) {

                case 1:
                    System.out.println("Enter Roll No:");
                    int r = sc.nextInt();

                    System.out.println("Enter Name:");
                    String n = sc.next();

                    System.out.println("Enter Class:");
                    String c = sc.next();

                    System.out.println("Enter Total Marks:");
                    int m = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                        "insert into student values(?,?,?,?)");

                    ps.setInt(1,r);
                    ps.setString(2,n);
                    ps.setString(3,c);
                    ps.setInt(4,m);

                    ps.executeUpdate();
                    System.out.println("Record Inserted");
                    break;

                case 2:
                    System.out.println("Enter Roll No:");
                    int r1 = sc.nextInt();

                    System.out.println("Enter New Name:");
                    String n1 = sc.next();

                    System.out.println("Enter New Class:");
                    String c1 = sc.next();

                    System.out.println("Enter New Marks:");
                    int m1 = sc.nextInt();

                    PreparedStatement ps1 = con.prepareStatement(
                        "update student set name=?, class=?, totalmarks=? where rollno=?");

                    ps1.setString(1,n1);
                    ps1.setString(2,c1);
                    ps1.setInt(3,m1);
                    ps1.setInt(4,r1);

                    ps1.executeUpdate();
                    System.out.println("Record Modified");
                    break;

                case 3:
                    System.out.println("Enter Roll No:");
                    int r2 = sc.nextInt();

                    PreparedStatement ps2 = con.prepareStatement(
                        "delete from student where rollno=?");

                    ps2.setInt(1,r2);
                    ps2.executeUpdate();

                    System.out.println("Record Deleted");
                    break;

                case 4:
                    System.out.println("Enter Roll No:");
                    int r3 = sc.nextInt();

                    PreparedStatement ps3 = con.prepareStatement(
                        "select * from student where rollno=?");

                    ps3.setInt(1,r3);

                    ResultSet rs = ps3.executeQuery();

                    while(rs.next()) {
                        System.out.println(rs.getInt(1)+" "+
                            rs.getString(2)+" "+
                            rs.getString(3)+" "+
                            rs.getInt(4));
                    }
                    break;

                case 5:
                    PreparedStatement ps4 = con.prepareStatement(
                        "select * from student");

                    ResultSet rs1 = ps4.executeQuery();

                    while(rs1.next()) {
                        System.out.println(rs1.getInt(1)+" "+
                            rs1.getString(2)+" "+
                            rs1.getString(3)+" "+
                            rs1.getInt(4));
                    }
                    break;

                case 6:
                    System.out.println("Thank You");
                    break;

                default:
                    System.out.println("Invalid Choice");
                }

            } while(ch != 6);

            con.close();
            sc.close();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}
