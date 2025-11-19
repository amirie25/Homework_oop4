package ro.emanuel.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import ro.emanuel.helper.DBHelper;
import ro.emanuel.pojo.Pat;

public class PatDAO {
	
	public static Pat getPatById(int id) throws ClassNotFoundException, SQLException {

		Connection con = DBHelper.getConnection();

		String q = "select * from tb1 where id = " + id;
		Statement s = con.createStatement();
		ResultSet rs = s.executeQuery(q);
		boolean exists = rs.next();

		if (exists == true) {
			return new Pat(rs.getInt("id"), rs.getString("material"), rs.getString("type"));
		}

		return null;

	}

}
