package com.wipro.weather.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
        private static Connection con;
		public static Connection getConnection() {
			if(con==null) {
				try {
					Class.forName("oracle.jdbc.driver.OracleDriver");
					String url="jdbc:oracle:thin:@localhost:1521:xe";
					String username="rakesh";
				    String password="rakesh";
				    
				    con=DriverManager.getConnection(url,username,password);
				}
				catch(Exception e) {
					System.out.println(e);
				}
			
		}
			return con;
	}

 }
