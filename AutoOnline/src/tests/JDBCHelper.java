package tests;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class JDBCHelper {

	public static Connection getPrdConnection() {
		Connection con = null;
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			con = DriverManager
					.getConnection(
							"jdbc:oracle:thin:duaol1_user/BLHtcm7OIi4VP8Cs5MQr@//10.177.17.94:1521/PRDDUAOL",
							"duaol1_user", "BLHtcm7OIi4VP8Cs5MQr");
			return con;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public static void cleanStmAndConn(Statement stmt, Connection con) {
		try {
			if (stmt != null)
				stmt.close();
		} catch (Exception e2) {
			e2.printStackTrace();
		}

		try {
			if (con != null)
				con.close();
		} catch (Exception e2) {
			e2.printStackTrace();
		}
	}
	

}
