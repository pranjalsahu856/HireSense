package hiresenseapp.dbutils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	
	private static Connection conn ; //static because only one copy of Connection object
	
	public static void openConnection(String dburl,String username, String password) {    //static method because no instance variable in the class
		try {
			conn = DriverManager.getConnection(dburl,username,password);    //getConnection throw SQLException 
			System.out.println("Connected Succesfully to the DataBase");
		}catch(SQLException ex){
			System.out.println("Cannot Open the Connection in DBConnection");
			ex.printStackTrace();
		}
	}
	
	public static Connection getConnection() throws SQLException{
		if(conn== null){
			throw new SQLException("Connecion not Opened!");
		}
		return conn;
	}
	
	public static void closeConnection() {
		if(conn!=null) {
			try{
				conn.close();   //close() throw SQLException
				System.out.println("Connection Closed");
			}catch(SQLException ex){
				System.out.println("Cannot Close  the Connection in DBConnection");
				ex.printStackTrace();
			}
		}
	}
	
}
