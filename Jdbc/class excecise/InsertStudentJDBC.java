/*Write a Java (JDBC) program to insert students details in a table and display number of rows affected.
Use below Database Credentials
Driver Class        :           com.mysql.jdbc.Driver
Default DB URL :            jdbc:mysql://localhost/ri_db
Username          :            test
Password           :            test123
Note : Table is already created. Table Structure is
Table Name : student
*/
import java.sql.*;
import java.util.Scanner;

public class InsertStudentJDBC {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            // 2  Establish Connection
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost/parul",
                    "root",
                    "1234"
            );

            // 3  Take Input
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Student Age: ");
            int age = sc.nextInt();

            //  SQL Query
            String sql = "INSERT INTO student (id, name, age) VALUES (?, ?, ?)";

            pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, id);
            pstmt.setString(2, name);
            pstmt.setInt(3, age);

            // 5 Execute
            int rows = pstmt.executeUpdate();

            // 6 Display Result
            System.out.println("Number of rows affected: " + rows);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();
                sc.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}

//javac -cp ".;mysql-connector-java-8.0.20.jar" InsertStudentJDBC.java