import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.*;
import java.util.Scanner;


class Address
{
	String city,country;
	public Address(String city, String country)
	{
		this.city = city;
		this.country = country;
	}
}
class Stundent
{
	String name;
	int id;
	String mobile;
	Address ad;
	public Stundent(String name,int id,String mobile,Address ad)
	{
		this.name = name;
		this.id = id;
		this.mobile = mobile;
		this.ad = ad;
	}
	public void insertData()
	{
		String connectionString = "jdbc:mysql://localhost:3306/credibledb";
		String user = "root";
		String password = "1234";

		String query = "INSERT INTO Student(name, email, city, country) VALUES (?,?, ?, ?)";

		try (Connection con = DriverManager.getConnection(connectionString, user, password);
			 PreparedStatement pstmt = con.prepareStatement(query)) {

			pstmt.setString(1, "Kunal");
			pstmt.setString(2, "mohsin@credibleacademy.com");
			pstmt.setString(3, "vadodara");
			pstmt.setString(4, "India");

			int rows = pstmt.executeUpdate();

			if (rows > 0) {
				System.out.println("Successfully Inserted Data");
			} else {
				System.out.println("Data not Inserted");
			}

		} catch (Exception e) {
			System.out.println(e);
		}
	}
	
	public void fetchData()
	{
		Scanner sc = new Scanner(System.in);

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            // 2  Establish Connection
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/credibledb",
                    "root",
                    "1234"
            );
            //  SQL Query
            String sql = "Select * from Student";

            pstmt = con.prepareStatement(sql);
            // 5 Execute
			ResultSet rs = pstmt.executeQuery();

            // 6 Display Result
            while (rs.next()) {
                // Extract data by column name (or index)
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                String city = rs.getString("city");
                String country = rs.getString("country");
                
                
                System.out.printf("ID: %d | Name: %s | Email: %s  |  City: %s  |  Country:  %s%n", id, name, email, city, country);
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
class TestConnectionByCommandLine
{
	public static void main(String[] args)
	{
		int choice;
		Scanner sc = new Scanner(System.in);
		Stundent s1 = null;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Insert Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Insert logic here...");
                    // call insert method
					Address ad1 = new Address("Gorakhpur","India");
					s1 = new Stundent("Priya",1103,"9897112266",ad1);
					s1.insertData();
                    break;

                case 2:
                    System.out.println("View logic here...");
                    // call view method
					s1.fetchData();
                    break;

                case 3:
                    System.out.println("Update logic here...");
                    // call update method
                    break;

                case 4:
                    System.out.println("Delete logic here...");
                    // call delete method
                    break;

                case 0:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);
	}
}


//javac -cp ".;mysql-connector-java-8.0.20.jar" TestConnectionByCommandLine.java