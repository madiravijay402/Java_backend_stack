package company_java;

import java.sql.Connection;
import java.sql.DriverManager;

public class demo {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/company";
        String username = "root";
        String password = "admin";   // change this

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connected to MySQL successfully!");
            con.close();
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
