package company_java;

import java.sql.DriverManager;
import java.sql.*;
public class SelectDemo {
	public static void main(String[]args) {
		String url = "jdbc:mysql://localhost:3306/company";
        String username = "root";
        String password = "admin";
        try {
        	Connection con=DriverManager.getConnection(url,username,password);
        	String query = "SELECT * FROM student";
        	Statement stmt = con.createStatement();
        	ResultSet rs = stmt.executeQuery(query);
        	
//        	UPDATE
//        	String query = "UPDATE student SET age=23 WHERE id=1";
//        	stmt.executeUpdate(query);
//        	5) DELETE
//        	String query = "DELETE FROM student WHERE id=1";
//        	stmt.executeUpdate(query);

        	
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getInt("age")
                );
            }

            con.close();

        }catch(Exception e) {
        	e.printStackTrace();
        }
	}
}
