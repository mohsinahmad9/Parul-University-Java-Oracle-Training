/*Write a Java (JDBC) program to connect with MySQL database and insert the given data in the table and display the table contents using ResultSet.

Use below Database Credentials

Driver Class : com.mysql.jdbc.Driver

Default DB URL : jdbc:mysql://localhost/ri_db

Username : test

Password : test123

Note : Table is already created

Table Name : STUDENT

id as int, name as varchar(30), average_marks as int.

Make id as primary key.
*/
import java.sql.*;
import java.util.Scanner;

public class StudentJDBC2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {

            // 1️⃣ Load Driver
            Class.forName("com.mysql.jdbc.Driver");

            // 2️⃣ Establish Connection
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost/ri_db",
                    "test",
                    "test123"
            );

            // 3️⃣ Take Input
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Average Marks: ");
            int marks = sc.nextInt();

            // 4️⃣ Insert Query
            String insertSQL = "INSERT INTO STUDENT (id, name, average_marks) VALUES (?, ?, ?)";
            pstmt = con.prepareStatement(insertSQL);

            pstmt.setInt(1, id);
            pstmt.setString(2, name);
            pstmt.setInt(3, marks);

            int rows = pstmt.executeUpdate();
            System.out.println("Number of rows affected: " + rows);

            // 5️⃣ Display Table Contents
            String selectSQL = "SELECT * FROM STUDENT";
            pstmt = con.prepareStatement(selectSQL);
            rs = pstmt.executeQuery();

            System.out.println("\n--- STUDENT TABLE DATA ---");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getInt("average_marks")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();
                sc.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}