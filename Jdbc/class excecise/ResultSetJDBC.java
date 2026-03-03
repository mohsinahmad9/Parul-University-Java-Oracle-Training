
import java.sql.*;
import java.util.Scanner;

public class ResultSetJDBC {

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
            //  SQL Query
            String sql = "Select * from student";

            pstmt = con.prepareStatement(sql);
            // 5 Execute
			ResultSet rs = pstmt.executeQuery();

            // 6 Display Result
            while (rs.next()) {
                // Extract data by column name (or index)
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                
                System.out.printf("ID: %d | Course: %s | Age: %d%n", id, name, age);
            }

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