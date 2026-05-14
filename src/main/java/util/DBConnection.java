package util;
import java.sql.*;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
public class DBConnection {
	
	
	
	
	
	public static Connection getConnection() throws IOException {
		
    Connection con=null;
    Properties props = new Properties();

    InputStream input =
    DBConnection.class
    .getClassLoader()
    .getResourceAsStream("util/db.properties");

    props.load(input);

    String url =
    props.getProperty("url");

    String username =
    props.getProperty("username");

    String password =
    props.getProperty("password");
	
	try {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		con=DriverManager.getConnection(url,username,password);
		
		
	}
	catch(Exception e) {
		
		e.printStackTrace();
	}
	return con;
	}
	

}
