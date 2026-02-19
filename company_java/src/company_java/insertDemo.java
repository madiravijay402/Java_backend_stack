package company_java;
import java.sql.*;
public class insertDemo {
	public static void main(String[]args) {
		String url="jdbc:mysql://localhost:3306/company";
		String username="root";
		String password="admin";
		try {
			Connection con=DriverManager.getConnection(url,username,password);
			String query="INSERT INTO student VALUES(1,'rudhra',32)";
			Statement stmt=con.createStatement();
			int rows = stmt.executeUpdate(query);
	        System.out.println(rows + " record inserted");
	        con.close();
		}catch (Exception e) {
            e.printStackTrace();
        }
	}
}
