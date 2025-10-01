package maven.com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class jdbcClass {
	public static void main(String[] args) {
		
		try {
//			 STEP 1
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("done");
			
//			STEP 2
			String url = "jdbc:mysql://localhost:3306/your_database_name?user=root&password=root";
			Connection connection = DriverManager.getConnection(url);
			System.out.println(connection);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

}
